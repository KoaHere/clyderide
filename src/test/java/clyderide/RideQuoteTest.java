package clyderide;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class RideQuoteTest {

    @Test
    void testUnusable() {
        Vehicle v = new Vehicle("Fiat", "500", 11, 2023);
        RideQuote real = new RideQuote(v, 10.0);

        assertEquals(0.0, real.calculateFare(), 0.01);
    }

    @Test
    void testLowFare() {
        Vehicle v = new Vehicle("Fiat", "500", 2, 2023);
        RideQuote real = new RideQuote(v, 10.0);

        assertEquals(10.0, real.calculateFare(), 0.01);
    }

    @Test
    void testMiddleFare() {
        Vehicle v = new Vehicle("BMW", "3 Series", 7, 2021);
        RideQuote real = new RideQuote(v, 10.0);
        assertEquals(15.0, real.calculateFare(), 0.01);
    }

    @Test
    void testTenBoundary() {
        Vehicle v = new Vehicle("Audi", "A4", 10, 2022);
        RideQuote real = new RideQuote(v, 10.0);
        assertEquals(20.0, real.calculateFare(), 0.01);
    }

    @Test
    void testWithDriver() {
        Vehicle v = new Vehicle("Audi", "A4", 9, 2022);
        v.addDriver(new Driver("John", 30, 0));
        RideQuote real = new RideQuote(v, 10.0);
        assertEquals(20.0, real.calculateFare(), 0.01);
    }

}


