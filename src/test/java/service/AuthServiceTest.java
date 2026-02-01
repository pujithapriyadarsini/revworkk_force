package service;

import com.revworkforce.dao.EmployeeDAO;
import com.revworkforce.model.Employee;
import com.revworkforce.service.AuthService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AuthServiceTest {

    @InjectMocks
    private AuthService authService;

    @Mock
    private EmployeeDAO employeeDAO;

    @Test
    void login_shouldReturnEmployee() {

        Employee mockEmployee = new Employee();
        mockEmployee.setEmployeeId(1);

        when(employeeDAO.login(1, "pass123"))
                .thenReturn(mockEmployee);

        Employee result = authService.login(1, "pass123");

        assertNotNull(result);
        assertEquals(1, result.getEmployeeId());
        verify(employeeDAO).login(1, "pass123");
    }
}

