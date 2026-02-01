package service;

import com.revworkforce.dao.NotificationDAO;
import com.revworkforce.model.Notification;
import com.revworkforce.service.NotificationService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class NotificationServiceTest {

    @InjectMocks
    private NotificationService notificationService;

    @Mock
    private NotificationDAO notificationDAO;

    // ------------------------------
    // CASE 1: Notifications present
    // ------------------------------
    @Test
    void viewMyNotifications_shouldDisplayAndMarkAsRead() {

        Notification n1 = new Notification(1, 10, "Leave approved", false);
        Notification n2 = new Notification(2, 10, "Meeting at 5 PM", true);

        List<Notification> list = Arrays.asList(n1, n2);

        when(notificationDAO.getEmployeeNotifications(10))
                .thenReturn(list);

        notificationService.viewMyNotifications(10);

        verify(notificationDAO).getEmployeeNotifications(10);
        verify(notificationDAO).markAllAsRead(10);
    }

    // ------------------------------
    // CASE 2: No notifications
    // ------------------------------
    @Test
    void viewMyNotifications_shouldNotMarkAsReadWhenEmpty() {

        when(notificationDAO.getEmployeeNotifications(20))
                .thenReturn(Collections.emptyList());

        notificationService.viewMyNotifications(20);

        verify(notificationDAO).getEmployeeNotifications(20);
        verify(notificationDAO, never()).markAllAsRead(anyInt());
    }
}
