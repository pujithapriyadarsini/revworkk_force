package dao;

import com.revworkforce.dao.NotificationDAO;
import com.revworkforce.model.Notification;
import com.revworkforce.util.DBConnection;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class NotificationDAOTest {

    @InjectMocks
    private NotificationDAO notificationDAO;

    @Mock
    private Connection mockConnection;

    @Mock
    private PreparedStatement mockPreparedStatement;

    @Mock
    private ResultSet mockResultSet;

    private MockedStatic<DBConnection> mockedDB;

    @BeforeEach
    void setUp() throws Exception {

        mockedDB = mockStatic(DBConnection.class);
        mockedDB.when(DBConnection::getConnection)
                .thenReturn(mockConnection);

        when(mockConnection.prepareStatement(anyString()))
                .thenReturn(mockPreparedStatement);
    }

    @AfterEach
    void tearDown() {
        mockedDB.close();
    }

    // ===================== addNotification =====================
    @Test
    void addNotification_shouldExecuteInsert() throws SQLException {

        notificationDAO.addNotification(1, "Test Notification");

        verify(mockPreparedStatement, times(1)).executeUpdate();
    }

    // ===================== getUnreadCount =====================
    @Test
    void getUnreadCount_shouldReturnCount() throws Exception {

        when(mockPreparedStatement.executeQuery())
                .thenReturn(mockResultSet);

        when(mockResultSet.next())
                .thenReturn(true);

        when(mockResultSet.getInt(1))
                .thenReturn(5);

        int count = notificationDAO.getUnreadCount(1);

        assertEquals(5, count);
    }

    // ===================== getEmployeeNotifications =====================
    @Test
    void getEmployeeNotifications_shouldReturnList() throws Exception {

        when(mockPreparedStatement.executeQuery())
                .thenReturn(mockResultSet);

        when(mockResultSet.next())
                .thenReturn(true, false);

        when(mockResultSet.getInt("notification_id"))
                .thenReturn(101);
        when(mockResultSet.getInt("employee_id"))
                .thenReturn(1);
        when(mockResultSet.getString("message"))
                .thenReturn("Hello");
        when(mockResultSet.getBoolean("is_read"))
                .thenReturn(false);

        List<Notification> list =
                notificationDAO.getEmployeeNotifications(1);

        assertEquals(1, list.size());
        assertEquals("Hello", list.get(0).getMessage());
    }

    // ===================== markAllAsRead =====================
    @Test
    void markAllAsRead_shouldExecuteUpdate() throws SQLException {

        notificationDAO.markAllAsRead(1);

        verify(mockPreparedStatement, times(1)).executeUpdate();
    }
}
