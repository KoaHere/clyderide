package clyderide;

import org.junit.jupiter.api.Test;

public class ClydeRideTestSuite {

    @Test
    void suiteDriverTest() {
        new DriverTest().testScoreNotNegative();
    }

    @Test
    void suiteVehicleTest() {
        new VehicleTest().testInvalidVehicleClassBecomesUnusable();
    }

    @Test
    void suiteRideQuoteTest() {
        new RideQuoteTest().testUnusable(); // or Unusable() if capital
    }
}