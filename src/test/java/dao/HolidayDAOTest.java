package dao;

import com.revworkforce.dao.HolidayDAO;
import com.revworkforce.model.Holiday;
import com.revworkforce.util.DBConnection;
import org.junit.jupiter.api.Test;
import org.mockito.MockedStatic;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class HolidayDAOTest {

    @Test
    void testGetAllHolidays() throws Exception {

        // MOCK JDBC OBJECTS
        Connection con = mock(Connection.class);
        PreparedStatement ps = mock(PreparedStatement.class);
        ResultSet rs = mock(ResultSet.class);

        // MOCK STATIC DBConnection
        try (MockedStatic<DBConnection> mockedDB = mockStatic(DBConnection.class)) {

            mockedDB.when(DBConnection::getConnection).thenReturn(con);
            when(con.prepareStatement(anyString())).thenReturn(ps);
            when(ps.executeQuery()).thenReturn(rs);

            // MOCK RESULTSET DATA (2 ROWS)
            when(rs.next()).thenReturn(true, true, false);

            when(rs.getInt("holiday_id")).thenReturn(1, 2);
            when(rs.getString("holiday_name"))
                    .thenReturn("New Year", "Independence Day");
            when(rs.getString("holiday_date"))
                    .thenReturn("2026-01-01", "2026-08-15");

            HolidayDAO dao = new HolidayDAO();
            List<Holiday> holidays = dao.getAllHolidays();

            assertNotNull(holidays);
            assertEquals(2, holidays.size());

            assertEquals("New Year", holidays.get(0).getName());
            assertEquals("Independence Day", holidays.get(1).getName());
        }
    }
}
