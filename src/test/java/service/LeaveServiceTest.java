package service;



import com.revworkforce.dao.HolidayDAO;
import com.revworkforce.dao.LeaveDAO;
import com.revworkforce.model.Holiday;
import com.revworkforce.model.LeaveRequest;
import com.revworkforce.service.LeaveService;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class LeaveServiceTest {

    // ---------- applyLeave ----------
    @Test
    void testApplyLeave_callsDAO() throws Exception {

        LeaveService service = new LeaveService();
        LeaveDAO mockLeaveDAO = mock(LeaveDAO.class);

        inject(service, "leaveDAO", mockLeaveDAO);

        service.applyLeave(101, "CL", "2026-01-01", "2026-01-02", "Personal");

        verify(mockLeaveDAO)
                .applyLeave(101, "CL", "2026-01-01", "2026-01-02", "Personal");
    }


    // ---------- cancelLeave ----------
    @Test
    void testCancelLeave_callsDAO() throws Exception {

        LeaveService service = new LeaveService();
        LeaveDAO mockLeaveDAO = mock(LeaveDAO.class);

        inject(service, "leaveDAO", mockLeaveDAO);

        service.cancelLeave(5, 101);

        verify(mockLeaveDAO).cancelLeave(5, 101);
    }

    // ---------- adminViewAllLeaves ----------
    @Test
    void testAdminViewAllLeaves_callsDAO() throws Exception {

        LeaveService service = new LeaveService();
        LeaveDAO mockLeaveDAO = mock(LeaveDAO.class);

        when(mockLeaveDAO.getAllLeaves()).thenReturn(List.of());

        inject(service, "leaveDAO", mockLeaveDAO);

        service.adminViewAllLeaves();

        verify(mockLeaveDAO).getAllLeaves();
    }

    // ---------- Utility: Reflection Injector ----------
    private void inject(Object target, String fieldName, Object mock)
            throws Exception {

        Field field = target.getClass().getDeclaredField(fieldName);
        field.setAccessible(true);
        field.set(target, mock);
    }
}
