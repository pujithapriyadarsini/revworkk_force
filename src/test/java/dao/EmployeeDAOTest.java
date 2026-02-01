package dao;




import com.revworkforce.dao.EmployeeDAO;
import com.revworkforce.model.Employee;
import com.revworkforce.util.DBConnection;
import org.junit.jupiter.api.Test;
import org.mockito.MockedStatic;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class EmployeeDAOTest {

    @Test
    void testLoginSuccess() throws Exception {

        // MOCK JDBC OBJECTS
        Connection con = mock(Connection.class);
        PreparedStatement ps = mock(PreparedStatement.class);
        ResultSet rs = mock(ResultSet.class);

        // MOCK STATIC DBConnection
        try (MockedStatic<DBConnection> mockedDB = mockStatic(DBConnection.class)) {

            mockedDB.when(DBConnection::getConnection).thenReturn(con);
            when(con.prepareStatement(anyString())).thenReturn(ps);
            when(ps.executeQuery()).thenReturn(rs);

            // RESULTSET BEHAVIOR
            when(rs.next()).thenReturn(true);
            when(rs.getInt("employee_id")).thenReturn(101);
            when(rs.getString("name")).thenReturn("John");
            when(rs.getString("role")).thenReturn("EMPLOYEE");
            when(rs.getInt("manager_id")).thenReturn(201);

            EmployeeDAO dao = new EmployeeDAO();
            Employee emp = dao.login(101, "pass123");

            assertNotNull(emp);
            assertEquals(101, emp.getEmployeeId());
            assertEquals("John", emp.getName());
            assertEquals("EMPLOYEE", emp.getRole());
        }
    }

    @Test
    void testLoginFailure() throws Exception {

        Connection con = mock(Connection.class);
        PreparedStatement ps = mock(PreparedStatement.class);
        ResultSet rs = mock(ResultSet.class);

        try (MockedStatic<DBConnection> mockedDB = mockStatic(DBConnection.class)) {

            mockedDB.when(DBConnection::getConnection).thenReturn(con);
            when(con.prepareStatement(anyString())).thenReturn(ps);
            when(ps.executeQuery()).thenReturn(rs);

            // NO RECORD FOUND
            when(rs.next()).thenReturn(false);

            EmployeeDAO dao = new EmployeeDAO();
            Employee emp = dao.login(999, "wrong");

            assertNull(emp);
        }
    }

    @Test
    void testAddEmployee() throws Exception {

        Connection con = mock(Connection.class);
        PreparedStatement ps = mock(PreparedStatement.class);

        try (MockedStatic<DBConnection> mockedDB = mockStatic(DBConnection.class)) {

            mockedDB.when(DBConnection::getConnection).thenReturn(con);
            when(con.prepareStatement(anyString())).thenReturn(ps);
            when(ps.executeUpdate()).thenReturn(1);

            EmployeeDAO dao = new EmployeeDAO();

            assertDoesNotThrow(() ->
                    dao.addEmployee(300, "Test", "EMPLOYEE", null, "pwd")
            );

            verify(ps, times(1)).executeUpdate();
        }
    }
}


