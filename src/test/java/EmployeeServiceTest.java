import com.example.model.Employee;


import com.example.repository.EmployeeRepository;
import com.example.service.EmployeeServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EmployeeServiceImplTest {

    @Mock
    private EmployeeRepository repo;

    @InjectMocks
    private EmployeeServiceImpl service;

    private Employee employee;

    @BeforeEach
    void setup() {
        employee = new Employee(1L, "Thomas", "ICC", 90000.0);
    }

    @Test
    void createEmployee_validInput_success() {
        when(repo.save(employee)).thenReturn(employee);

        Employee saved = service.createEmployee(employee);

        assertNotNull(saved);
        assertEquals("Thomas", saved.getName());
        verify(repo, times(1)).save(employee);
    }

    @Test
    void createEmployee_nullName_throwsException() {
        Employee invalid = new Employee(2L, null, "ICC", 90000.0);

        assertThrows(IllegalArgumentException.class, () -> service.createEmployee(invalid));
        verify(repo, never()).save(any());
    }

    @Test
    void createEmployee_blankName_throwsException() {
        Employee invalid = new Employee(2L, "   ", "ICC", 90000.0);

        assertThrows(IllegalArgumentException.class, () -> service.createEmployee(invalid));
        verify(repo, never()).save(any());
    }

    @Test
    void createEmployee_salaryZero_throwsException() {
        Employee invalid = new Employee(3L, "Jane", "Finance", 0.0);

        assertThrows(IllegalArgumentException.class, () -> service.createEmployee(invalid));
        verify(repo, never()).save(any());
    }

    @Test
    void createEmployee_salaryNegative_throwsException() {
        Employee invalid = new Employee(3L, "Jane", "Finance", -1000.0);

        assertThrows(IllegalArgumentException.class, () -> service.createEmployee(invalid));
        verify(repo, never()).save(any());
    }

    @Test
    void getEmpById_validId_success() {
        when(repo.findById(1L)).thenReturn(Optional.of(employee));

        Employee found = service.getEmpById(1L);

        assertEquals("Thomas", found.getName());
        verify(repo, times(1)).findById(1L);
    }

    @Test
    void getEmpById_invalidId_throwsException() {
        when(repo.findById(99L)).thenReturn(Optional.empty());
        assertThrows(NoSuchElementException.class, () -> service.getEmpById(99L));
    }

    @Test
    void getAllEmployees_success() {
        List<Employee> employees = Arrays.asList(employee, new Employee(2L, "Alice", "HR", 45000.0));
        when(repo.findAll()).thenReturn(employees);

        List<Employee> result = service.getAllEmployees();

        assertEquals(2, result.size());
        verify(repo, times(1)).findAll();
    }

    @Test
    void updateEmployee_validId_success() {
        Employee updated = new Employee(1L, "Thomas", "Finance", 60000.0);

        when(repo.findById(1L)).thenReturn(Optional.of(employee));
        when(repo.save(any(Employee.class))).thenReturn(updated);

        Employee result = service.updateEmployee(1L, updated);

        assertEquals("Thomas", result.getName());
        assertEquals("Finance", result.getDepartment());
        assertEquals(60000, result.getSalary());
        verify(repo, times(1)).save(any(Employee.class));
    }

    @Test
    void updateEmployee_invalidId_throwsException() {
        Employee updated = new Employee(1L, "Thomas", "ICC", 90000.0);

        when(repo.findById(1L)).thenReturn(Optional.empty());

        assertThrows(NoSuchElementException.class, () -> service.updateEmployee(1L, updated));
    }

    @Test
    void updateEmployee_nullName_throwsException() {
        Employee updated = new Employee(1L, null, "ICC", 90000.0);

        when(repo.findById(1L)).thenReturn(Optional.of(employee));

        assertThrows(IllegalArgumentException.class, () -> service.updateEmployee(1L, updated));
        verify(repo, never()).save(any());
    }

    @Test
    void updateEmployee_blankName_throwsException() {
        Employee updated = new Employee(1L, "   ", "ICC", 90000.0);

        when(repo.findById(1L)).thenReturn(Optional.of(employee));

        assertThrows(IllegalArgumentException.class, () -> service.updateEmployee(1L, updated));
        verify(repo, never()).save(any());
    }

    @Test
    void updateEmployee_salaryZero_throwsException() {
        Employee updated = new Employee(1L, "Thomas", "ICC", 0.0);

        when(repo.findById(1L)).thenReturn(Optional.of(employee));

        assertThrows(IllegalArgumentException.class, () -> service.updateEmployee(1L, updated));
        verify(repo, never()).save(any());
    }

    @Test
    void updateEmployee_salaryNegative_throwsException() {
        Employee updated = new Employee(1L, "Thomas", "ICC", -2000.0);

        when(repo.findById(1L)).thenReturn(Optional.of(employee));

        assertThrows(IllegalArgumentException.class, () -> service.updateEmployee(1L, updated));
        verify(repo, never()).save(any());
    }

    @Test
    void deleteEmployee_validId_success() {
        when(repo.existsById(1L)).thenReturn(true);

        service.deleteEmployee(1L);

        verify(repo, times(1)).deleteById(1L);
    }

    @Test
    void deleteEmployee_invalidId_throwsException() {
        when(repo.existsById(99L)).thenReturn(false);

        assertThrows(NoSuchElementException.class, () -> service.deleteEmployee(99L));
        verify(repo, never()).deleteById(anyLong());
    }
}
