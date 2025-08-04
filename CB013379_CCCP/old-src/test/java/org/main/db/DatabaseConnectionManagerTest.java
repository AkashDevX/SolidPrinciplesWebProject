package org.main.db;

import static org.junit.Assert.*;
import org.junit.Test;
import java.sql.Connection;

public class DatabaseConnectionManagerTest {
    @Test
    public void testSingletonInstance() {
        DatabaseConnectionManager instance1 = DatabaseConnectionManager.getInstance();
        DatabaseConnectionManager instance2 = DatabaseConnectionManager.getInstance();
        assertSame(instance1, instance2);
    }

    @Test
    public void testGetConnection() {
        DatabaseConnectionManager instance = DatabaseConnectionManager.getInstance();
        Connection connection = instance.getConnection();
        assertNotNull(connection);
    }
}
