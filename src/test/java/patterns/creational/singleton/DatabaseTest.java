package patterns.creational.singleton;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class DatabaseTest {

    @Test
    void getInstance() {
        Database firstCall = Database.getInstance();
        Database secondCall = Database.getInstance();

        firstCall.connect();
        secondCall.connect();

        assertEquals(firstCall, secondCall);
    }
}