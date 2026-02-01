package dao;





import com.revworkforce.dao.GoalDAO;
import com.revworkforce.model.Goal;
import com.revworkforce.util.DBConnection;
import org.junit.jupiter.api.Test;
import org.mockito.MockedStatic;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class GoalDAOTest {

    // ================= ADD GOAL =================
    @Test
    void testAddGoal() throws Exception {

        Connection con = mock(Connection.class);
        PreparedStatement ps = mock(PreparedStatement.class);

        try (MockedStatic<DBConnection> mockedDB = mockStatic(DBConnection.class)) {

            mockedDB.when(DBConnection::getConnection).thenReturn(con);
            when(con.prepareStatement(anyString())).thenReturn(ps);
            when(ps.executeUpdate()).thenReturn(1);

            GoalDAO dao = new GoalDAO();

            assertDoesNotThrow(() ->
                    dao.addGoal(101, "Complete Spring Project", "2026-03-01")
            );

            verify(ps, times(1)).executeUpdate();
        }
    }

    // ================= GET EMPLOYEE GOALS =================
    @Test
    void testGetEmployeeGoals() throws Exception {

        Connection con = mock(Connection.class);
        PreparedStatement ps = mock(PreparedStatement.class);
        ResultSet rs = mock(ResultSet.class);

        try (MockedStatic<DBConnection> mockedDB = mockStatic(DBConnection.class)) {

            mockedDB.when(DBConnection::getConnection).thenReturn(con);
            when(con.prepareStatement(anyString())).thenReturn(ps);
            when(ps.executeQuery()).thenReturn(rs);

            when(rs.next()).thenReturn(true, false);

            when(rs.getInt("goal_id")).thenReturn(1);
            when(rs.getString("description")).thenReturn("Learn Mockito");
            when(rs.getString("deadline")).thenReturn("2026-02-01");
            when(rs.getString("status")).thenReturn("IN_PROGRESS");

            GoalDAO dao = new GoalDAO();
            List<Goal> goals = dao.getEmployeeGoals(101);

            assertNotNull(goals);
            assertEquals(1, goals.size());
            assertEquals("Learn Mockito", goals.get(0).getDescription());
        }
    }

    // ================= GET TEAM GOALS =================
    @Test
    void testGetTeamGoals() throws Exception {

        Connection con = mock(Connection.class);
        PreparedStatement ps = mock(PreparedStatement.class);
        ResultSet rs = mock(ResultSet.class);

        try (MockedStatic<DBConnection> mockedDB = mockStatic(DBConnection.class)) {

            mockedDB.when(DBConnection::getConnection).thenReturn(con);
            when(con.prepareStatement(anyString())).thenReturn(ps);
            when(ps.executeQuery()).thenReturn(rs);

            when(rs.next()).thenReturn(true, false);

            when(rs.getInt("goal_id")).thenReturn(10);
            when(rs.getInt("employee_id")).thenReturn(201);
            when(rs.getString("name")).thenReturn("Alice");
            when(rs.getString("description")).thenReturn("Finish Backend");
            when(rs.getString("deadline")).thenReturn("2026-04-01");
            when(rs.getString("status")).thenReturn("PENDING");

            GoalDAO dao = new GoalDAO();
            List<Goal> goals = dao.getTeamGoals(301);

            assertNotNull(goals);
            assertEquals(1, goals.size());
            assertEquals("Alice", goals.get(0).getEmployeeName());
        }
    }
}

