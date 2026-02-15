package data;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;
import dal.DatabaseConnection;
import java.sql.Connection;

public class DatabaseConnectionTest {

    @Test
    @DisplayName("Verify Singleton: multiple calls return same instance")
    public void testSingletonInstance() {
        DatabaseConnection instance1 = DatabaseConnection.getInstance();
        DatabaseConnection instance2 = DatabaseConnection.getInstance();
        assertNotNull(instance1, "Instance 1 should not be null");
        assertNotNull(instance2, "Instance 2 should not be null");
        assertSame(instance1, instance2, "Both instances should be the same");
    }

    @Test
    @DisplayName("Test connection is established")
    public void testConnectionEstablished() {
        DatabaseConnection dbConn = DatabaseConnection.getInstance();
        Connection conn = dbConn.getConnection();
        assertNotNull(conn, "Connection should not be null");
    }

    @Test
    @DisplayName("Test connection consistency")
    public void testConnectionConsistency() {
        DatabaseConnection instance = DatabaseConnection.getInstance();
        Connection conn1 = instance.getConnection();
        Connection conn2 = instance.getConnection();
        assertSame(conn1, conn2, "Should return same connection object");
    }
}