package service;


import com.revworkforce.dao.GoalDAO;
import com.revworkforce.model.Goal;
import com.revworkforce.service.GoalService;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.List;

import static org.mockito.Mockito.*;

class GoalServiceTest {



    @Test
    void testManagerGoalTracking_noGoals() throws Exception {

        GoalService service = new GoalService();
        GoalDAO mockDao = mock(GoalDAO.class);

        when(mockDao.getTeamGoals(20)).thenReturn(List.of());

        Field daoField = GoalService.class.getDeclaredField("dao");
        daoField.setAccessible(true);
        daoField.set(service, mockDao);

        service.managerGoalTracking(20);

        verify(mockDao).getTeamGoals(20);
    }
}
