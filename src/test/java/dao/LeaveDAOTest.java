package dao;

import com.revworkforce.dao.LeaveDAO;
import com.revworkforce.util.DBConnection;
import org.junit.jupiter.api.*;
import org.mockito.*;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class LeaveDAOTest {

    @InjectMocks
    private LeaveDAO leaveDAO;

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

        when(mockPreparedStatement.executeUpdate())
                .thenReturn(1);

        when(mockPreparedStatement.executeQuery())
                .thenReturn(mockResultSet);

        when(mockResultSet.next())
                .thenReturn(true);
    }

    @AfterEach
    void tearDown() {
        mockedDB.close();
    }

    @Test
    void applyLeave_shouldInsertLeaveRequest() throws SQLException {

        leaveDAO.applyLeave(
                3,
                "CL",
                "2026-02-10",
                "2026-02-11",
                "JUnit Leave Test"
        );

        verify(mockPreparedStatement, times(1)).executeUpdate();
    }
}
