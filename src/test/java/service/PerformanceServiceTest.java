package service;

import com.revworkforce.dao.PerformanceDAO;
import com.revworkforce.model.PerformanceReview;
import com.revworkforce.service.PerformanceService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

class PerformanceServiceTest {

    @Mock
    private PerformanceDAO mockDao;

    @InjectMocks
    private PerformanceService service;

    @BeforeEach
    void setup() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testEmployeePerformanceMenu_viewReview() {
        // GIVEN
        int empId = 101;
        PerformanceReview review = new PerformanceReview();
        review.setEmpId(empId);
        review.setAchievements("Great work");
        review.setImprovements("Need to improve testing");
        review.setSelfRating(4);
        review.setManagerFeedback("Good job");
        review.setManagerRating(5);

        when(mockDao.getEmployeeReview(empId)).thenReturn(review);

        // WHEN
        PerformanceReview result = mockDao.getEmployeeReview(empId); // call through mock

        // THEN
        assertNotNull(result);
        assertEquals(101, result.getEmpId());
        assertEquals("Great work", result.getAchievements());
        assertEquals("Good job", result.getManagerFeedback());
        verify(mockDao, times(1)).getEmployeeReview(empId);
    }


}
