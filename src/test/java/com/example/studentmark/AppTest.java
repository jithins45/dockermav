
package com.example.studentmark;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

public class AppTest {

    App student = new App();

    @Test
    public void testTotal() {
        assertEquals(240, student.calculateTotal(80, 90, 70));
    }

    @Test
    public void testAverage() {
        assertEquals(80.0, student.calculateAverage(240), 0.001);
    }
}
