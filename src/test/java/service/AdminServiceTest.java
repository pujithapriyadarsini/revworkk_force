package service;

import com.revworkforce.dao.EmployeeDAO;
import com.revworkforce.dao.LeaveDAO;
import com.revworkforce.model.Employee;
import com.revworkforce.service.AdminService;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;
import java.util.Scanner;

import static org.mockito.Mockito.*;

class AdminServiceTest {

    private void setPrivateField(Object target, String fieldName, Object value)
            throws Exception {
        Field field = target.getClass().getDeclaredField(fieldName);
        field.setAccessible(true);
        field.set(target, value);
    }

    @Test
    void testSendAnnouncementUI() throws Exception {

        // create service
        AdminService service = new AdminService();

        // mocks
        Scanner sc = mock(Scanner.class);
        EmployeeDAO employeeDAO = mock(EmployeeDAO.class);
        LeaveDAO leaveDAO = mock(LeaveDAO.class);

        // inject mocks
        setPrivateField(service, "sc", sc);
        setPrivateField(service, "employeeDAO", employeeDAO);
        setPrivateField(service, "leaveDAO", leaveDAO);

        // mock input
        when(sc.nextLine()).thenReturn("Important notice");

        // mock employees
        Employee e1 = new Employee(101, "A", "EMPLOYEE", 201);
        Employee e2 = new Employee(102, "B", "EMPLOYEE", 201);

        when(employeeDAO.getAllEmployees()).thenReturn(List.of(e1, e2));

        // INVOKE PRIVATE METHOD
        Method method =
                AdminService.class.getDeclaredMethod("sendAnnouncementUI");
        method.setAccessible(true);
        method.invoke(service);

        // verify
        verify(employeeDAO).getAllEmployees();
    }
}
