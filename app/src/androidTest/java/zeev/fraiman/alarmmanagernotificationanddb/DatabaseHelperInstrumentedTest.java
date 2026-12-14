package zeev.fraiman.alarmmanagernotificationanddb;

import android.content.Context;

import androidx.test.ext.junit.runners.AndroidJUnit4;
import androidx.test.platform.app.InstrumentationRegistry;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;

import java.util.List;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

@RunWith(AndroidJUnit4.class)
public class DatabaseHelperInstrumentedTest {

    private DatabaseHelper dbHelper;

    @Before
    public void setUp() {
        Context context = InstrumentationRegistry.getInstrumentation().getTargetContext();
        dbHelper = DatabaseHelper.getInstance(context);
        dbHelper.deleteNotificationsBefore(Long.MAX_VALUE);
    }

    @After
    public void tearDown() {
        dbHelper.deleteNotificationsBefore(Long.MAX_VALUE);
    }

    @Test
    public void insertAndDeleteNotification_removesExactRowById() {
        long futureTime = System.currentTimeMillis() + 60_000L;
        int id = dbHelper.insertNotification("Test reminder", futureTime);

        assertTrue(id > 0);
        List<NotificationItem> afterInsert = dbHelper.getAllNotifications();
        assertEquals(1, afterInsert.size());
        assertEquals(id, afterInsert.get(0).getId());
        assertEquals("Test reminder", afterInsert.get(0).getMessage());
        assertEquals(futureTime, afterInsert.get(0).getTriggerTime());

        assertTrue(dbHelper.deleteNotification(id));
        assertFalse(dbHelper.deleteNotification(id));
        assertTrue(dbHelper.getAllNotifications().isEmpty());
    }

    @Test
    public void getFutureNotifications_andDeleteNotificationsBefore_filterByTime() {
        long now = System.currentTimeMillis();
        dbHelper.insertNotification("Past reminder", now - 10_000L);
        int futureId = dbHelper.insertNotification("Future reminder", now + 60_000L);

        List<NotificationItem> futureItems = dbHelper.getFutureNotifications(now);
        assertEquals(1, futureItems.size());
        assertEquals(futureId, futureItems.get(0).getId());

        int deletedPast = dbHelper.deleteNotificationsBefore(now);
        assertEquals(1, deletedPast);
        assertEquals(1, dbHelper.getAllNotifications().size());
    }
}
