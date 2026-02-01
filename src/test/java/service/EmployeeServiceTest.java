package service;





import com.revworkforce.service.EmployeeService;
import com.revworkforce.util.DBConnection;
import org.junit.jupiter.api.Test;
import org.mockito.MockedStatic;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.Scanner;

import static org.mockito.Mockito.*;

class EmployeeServiceTest {

    @Test
    void testUpdateProfile_success() throws Exception {

        // Arrange
        EmployeeService service = new EmployeeService();

        Scanner sc = mock(Scanner.class);
        Connection con = mock(Connection.class);
        PreparedStatement ps = mock(PreparedStatement.class);

        when(sc.next()).thenReturn(
                "9876543210",      // phone
                "test@mail.com",   // email
                "Hyderabad",       // address
                "newpass"          // password
        );

        when(con.prepareStatement(anyString())).thenReturn(ps);
        when(ps.executeUpdate()).thenReturn(1);

        // STATIC MOCK
        try (MockedStatic<DBConnection> mockedDB = mockStatic(DBConnection.class)) {
            mockedDB.when(DBConnection::getConnection).thenReturn(con);

            // Act
            service.updateProfile(101, sc);
        }

        // Assert (verify JDBC calls)
        verify(ps).setString(1, "9876543210");
        verify(ps).setString(2, "test@mail.com");
        verify(ps).setString(3, "Hyderabad");
        verify(ps).setString(4, "newpass");
        verify(ps).setInt(5, 101);
        verify(ps).executeUpdate();
    }
}


