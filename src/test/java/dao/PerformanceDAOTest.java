package dao;


import com.revworkforce.dao.PerformanceDAO;
import com.revworkforce.model.PerformanceReview;
import com.revworkforce.util.DBConnection;
import org.junit.jupiter.api.Test;
import org.mockito.MockedStatic;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class PerformanceDAOTest {

    // ================= SUBMIT REVIEW =================
    @Test
    void testSubmitReview() throws Exception {

        Connection con = mock(Connection.class);
        PreparedStatement ps = mock(PreparedStatement.class);

        PerformanceReview pr = new PerformanceReview();
        pr.setEmpId(101);
        pr.setAchievements("Completed modules");
        pr.setImprovements("Time management");
        pr.setSelfRating(4);

        try (MockedStatic<DBConnection> mockedDB = mockStatic(DBConnection.class)) {

            mockedDB.when(DBConnection::getConnection).thenReturn(con);
            when(con.prepareStatement(anyString())).thenReturn(ps);
            when(ps.executeUpdate()).thenReturn(1);

            PerformanceDAO dao = new PerformanceDAO();

            assertDoesNotThrow(() -> dao.submitReview(pr));

            verify(ps, times(1)).executeUpdate();
        }
    }

    // ================= GET EMPLOYEE REVIEW =================
    @Test
    void testGetEmployeeReview() throws Exception {

        Connection con = mock(Connection.class);
        PreparedStatement ps = mock(PreparedStatement.class);
        ResultSet rs = mock(ResultSet.class);

        try (MockedStatic<DBConnection> mockedDB = mockStatic(DBConnection.class)) {

            mockedDB.when(DBConnection::getConnection).thenReturn(con);
            when(con.prepareStatement(anyString())).thenReturn(ps);
            when(ps.executeQuery()).thenReturn(rs);

            when(rs.next()).thenReturn(true);
            when(rs.getString("accomplishments")).thenReturn("Good work");
            when(rs.getString("improvements")).thenReturn("Improve communication");
            when(rs.getInt("self_rating")).thenReturn(4);
            when(rs.getString("manager_feedback")).thenReturn("Well done");
            when(rs.getInt("manager_rating")).thenReturn(5);

            PerformanceDAO dao = new PerformanceDAO();
            PerformanceReview review = dao.getEmployeeReview(101);

            assertNotNull(review);
            assertEquals(4, review.getSelfRating());
            assertEquals(5, review.getManagerRating());
        }
    }

    // ================= GET TEAM REVIEWS =================
    @Test
    void testGetTeamReviews() throws Exception {

        Connection con = mock(Connection.class);
        PreparedStatement ps = mock(PreparedStatement.class);
        ResultSet rs = mock(ResultSet.class);

        try (MockedStatic<DBConnection> mockedDB = mockStatic(DBConnection.class)) {

            mockedDB.when(DBConnection::getConnection).thenReturn(con);
            when(con.prepareStatement(anyString())).thenReturn(ps);
            when(ps.executeQuery()).thenReturn(rs);

            when(rs.next()).thenReturn(true, false);

            when(rs.getInt("review_id")).thenReturn(10);
            when(rs.getInt("employee_id")).thenReturn(201);
            when(rs.getString("name")).thenReturn("Alice");
            when(rs.getString("accomplishments")).thenReturn("Project delivery");
            when(rs.getInt("self_rating")).thenReturn(5);

            PerformanceDAO dao = new PerformanceDAO();
            List<PerformanceReview> list = dao.getTeamReviews(301);

            assertNotNull(list);
            assertEquals(1, list.size());
            assertEquals(10, list.get(0).getReviewId());
            assertEquals(201, list.get(0).getEmpId());
        }
    }

    // ================= SUBMIT MANAGER FEEDBACK =================
    @Test
    void testSubmitManagerFeedback() throws Exception {

        Connection con = mock(Connection.class);
        PreparedStatement ps = mock(PreparedStatement.class);

        try (MockedStatic<DBConnection> mockedDB = mockStatic(DBConnection.class)) {

            mockedDB.when(DBConnection::getConnection).thenReturn(con);
            when(con.prepareStatement(anyString())).thenReturn(ps);
            when(ps.executeUpdate()).thenReturn(1);

            PerformanceDAO dao = new PerformanceDAO();

            assertDoesNotThrow(() ->
                    dao.submitManagerFeedback(10, "Excellent", 5)
            );

            verify(ps, times(1)).executeUpdate();
        }
    }
}

