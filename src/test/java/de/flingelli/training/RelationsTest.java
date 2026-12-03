package de.flingelli.training;

import org.testng.Assert;
import org.testng.annotations.Test;


public class RelationsTest {

    @Test(groups = {"de.flingelli.training.Relations"})
    public void testGreaterThan() {
        Assert.assertTrue(new Relations().isGreaterThan(10, 9));
    }

    @Test(groups = {"de.flingelli.training.Relations"})
    public void testNotGreaterThan() {
        Assert.assertFalse(new Relations().isGreaterThan(1, 9));
    }

    @Test(groups = {"de.flingelli.training.Relations"})
    public void testEquals() {
        Assert.assertFalse(new Relations().isGreaterThan(6, 6));
    }
}
