package clyderide;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class DriverTest {

    @Test
    void testNormalDriver() {
        Driver d = new Driver("John", 30, 0);
        assertEquals(1.0, d.experienceScore(), 0.01);
    }

    @Test
    void testYoungDriver() {
        Driver d = new Driver("timmy", 20, 0);
        assertEquals(0.6, d.experienceScore(), 0.01);
    }

    @Test
    void testOldDriver() {
        Driver d = new Driver("tom", 80, 0);
        assertEquals(0.8, d.experienceScore(), 0.01);
    }

    @Test
    void testYoungBoundary() {
        Driver d = new Driver("herald", 25, 0);
        assertEquals(1, d.experienceScore(), 0.01);
    }

    @Test
    void testOldBoundary() {
        Driver d = new Driver("herald", 75, 0);
        assertEquals(0.8, d.experienceScore(), 0.01);
    }

    @Test
    void testComplaints() {
        Driver d = new Driver("John", 30, 2);
        assertEquals(0.6, d.experienceScore(), 0.01);
    }

    @Test
    void testScoreNotNegative() {
        Driver d = new Driver("Ann", 30, 10);
        assertEquals(0.0, d.experienceScore(), 0.01);
    }

    @Test
    void testYoungDriverWithComplaints() {
        Driver d = new Driver("Amy", 20, 1);
        assertEquals(0.4, d.experienceScore(), 0.01);
    }

    @Test
    void testOldDriverWithComplaints() {
        Driver d = new Driver("Bob", 80, 2);
        assertEquals(0.4, d.experienceScore(), 0.01);
    }




}
