package clyderide;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class VehicleTest {

    @Test
    void testAddDriver() {
        Vehicle v = new Vehicle("Fiat", "500", 2, 2023);
        Driver d = new Driver("John", 30, 0);
        assertEquals(1, v.addDriver(d));
    }

    @Test
    void testRemoveExistingDriver() {
        Vehicle v = new Vehicle("Kia", "Picanto", 3, 2017);
        v.addDriver(new Driver("John", 30, 0));
        assertTrue(v.removeDriverByName("John"));
    }

    @Test
    void testRemoveNonExistingDriver() {
        Vehicle v = new Vehicle("Fiat", "500", 2, 2024);
        assertFalse(v.removeDriverByName("Bob"));
    }

    @Test
    void testDriverExperienceReturnsHighestScore() {
        Vehicle v = new Vehicle("Vauxhall", "Corsa", 5, 2021);
        v.addDriver(new Driver("Young", 20, 0)); // 0.6
        v.addDriver(new Driver("Older", 30, 0)); // 1.0
        assertEquals(1.0, v.driverExperience(), 0.01);
    }

    @Test
    void testNoDriversExperienceIsZero() {
        Vehicle v = new Vehicle("Ford", "Focus", 3, 2018);
        assertEquals(0.0, v.driverExperience(), 0.01);
    }

    @Test
    void testInvalidVehicleClassBecomesUnusable() {
        Vehicle v = new Vehicle("Honda", "Civic", 11, 2017);
        assertEquals(100, v.vehicleRating());
    }

    @Test
    void testRemoveOneOfMultipleDriversSameName() {
        Vehicle v = new Vehicle("Volkswagen", "Golf", 3, 2021);
        v.addDriver(new Driver("John", 30, 0));
        v.addDriver(new Driver("John", 20, 0));
        assertTrue(v.removeDriverByName("John"));
    }
}