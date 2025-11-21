// File: src/test/java/ca/sfu/cmpt276/g15/AppTest.java  
package ca.sfu.cmpt276.g15;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

import ca.sfu.cmpt276.g15.game.Clock;
import ca.sfu.cmpt276.g15.game.Score;

/**
 * 
 * Why: fail fast if required asset isn't on classpath.
 */
class AppTest {

    //Clock tests
    @Test
    void testClockStartAtZero() {
        Clock c = new Clock();
        assertEquals("0:00", c.getElapsedTime(), "Clock should start at 0:00");
 
    }
    @Test
    void testClockAfterStart() {
        Clock c = new Clock();
        c.start();
        assertEquals("0:00", c.getElapsedTime(), "Clock should show 0:00 immediately after start");
    }
    @Test
    void testClockCountSeconds() {
        Clock c = new Clock();
        c.start();
        c.update();
        assertEquals("0:00", c.getElapsedTime(), "Clock should show 0:00 after start and update without delay");

    }
    //Score tests

    @Test 
    void testScoreStartsAtZero() {
        Score s = new Score();
        assertEquals(0, s.getTotal(), "Score should start at 0");
    }
    @Test
    void testScoreAdd() {
        Score s = new Score();
        s.add(100);
        assertEquals(100, s.getTotal(), "Score should be 100 after adding 100 points");
    }
    @Test
    void testScoreMultipleAdds() {
        Score s = new Score();
        s.add(100);
        s.add(100);
        assertEquals(200, s.getTotal(), "Score should be 200 after adding 100 and 100 points");
    }
    
    @Test
    void testScoreSubtract() {
        Score s = new Score();
        s.add(100);
        s.subtract(50);
        assertEquals(50, s.getTotal(), "Score should be 50 after adding 100 and subtracting 50 points");

    }
    @Test
    void testScoreIsNegative() {
        Score s = new Score();
        s.subtract(50);
        assertEquals(true, s.isNegative(), "Score should be negative after subtracting 50 points from 0");
    }

    //crystals
    @Test
    void testCrystalCollectionIncreasesScore() {
        Score s = new Score();
        s.add(25); // Simulate collecting a crystal
        assertEquals(25, s.getTotal(), "Score should increase by 25 after collecting a crystal");
    }

    

}
