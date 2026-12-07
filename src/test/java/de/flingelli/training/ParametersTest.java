package de.flingelli.training;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.Assert;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class ParametersTest {
    private static final Logger LOGGER = LoggerFactory.getLogger(ParametersTest.class);

    @Parameters({"a", "b"})
    @Test
    public void testAdd(@Optional("0") int x, @Optional("0")int y) {
        LOGGER.info("testAdd: x= {}, y = {}", x, y);
        Assert.assertEquals(new SimpleMaths().add(x, y), x + y);
    }

    @Parameters({"a", "b"})
    @Test
    public void testMultiply(@Optional("0")int x, @Optional("0")int y) {
        LOGGER.info("testMultiply: x= {}, y = {}", x, y);
        Assert.assertEquals(new SimpleMaths().multiply(x, y), x * y);
    }

    @Parameters("radius")
    @Test
    public void testCircleArea(@Optional("3.0") double radius) {
        LOGGER.info("testCircleArea: radius = {}", radius);
        Assert.assertEquals(new Geometry().getCircleArea(radius), Math.pow(radius, 2) * Math.PI, 0.0001);
    }
}
