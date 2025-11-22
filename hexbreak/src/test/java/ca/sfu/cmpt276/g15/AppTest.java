// File: src/test/java/ca/sfu/cmpt276/g15/AppTest.java  
package ca.sfu.cmpt276.g15;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import ca.sfu.cmpt276.g15.entity.Witch;
import ca.sfu.cmpt276.g15.entity.Wizard;
import ca.sfu.cmpt276.g15.game.Clock;
import ca.sfu.cmpt276.g15.game.Game;
import ca.sfu.cmpt276.g15.game.Score;
import ca.sfu.cmpt276.g15.interact.BonusSigil;
import ca.sfu.cmpt276.g15.interact.Crystal;
import ca.sfu.cmpt276.g15.interact.DarkPoison;
import ca.sfu.cmpt276.g15.world.Board;
import ca.sfu.cmpt276.g15.world.Direction;
import ca.sfu.cmpt276.g15.world.Point2;

/**
 * 
 * Why: fail fast if required asset isn't on classpath.
 */
class AppTest {

    //Clock tests
    @Test
    @DisplayName("Test clock starts at 0:00")
    void testClockStartAtZero() {
        Clock c = new Clock();
        assertEquals("0:00", c.getElapsedTime(), "Clock should start at 0:00");
 
    }
    @Test
    @DisplayName("Test clock after start")
    void testClockAfterStart() {
        Clock c = new Clock();
        c.start();
        assertEquals("0:00", c.getElapsedTime(), "Clock should show 0:00 immediately after start");
    }
    @Test
    @DisplayName("Test clock after start and update")
    void testClockCountSeconds() {
        Clock c = new Clock();
        c.start();
        c.update();
        assertEquals("0:00", c.getElapsedTime(), "Clock should show 0:00 after start and update without delay");

    }
    //Score tests

    @Test 
    @DisplayName("Test score starts at zero")
    void testScoreStartsAtZero() {
        Score s = new Score();
        assertEquals(0, s.getTotal(), "Score should start at 0");
    }
    @Test
    @DisplayName("Test score add")
    void testScoreAdd() {
        Score s = new Score();
        s.add(100);
        assertEquals(100, s.getTotal(), "Score should be 100 after adding 100 points");
    }
    @Test
    @DisplayName("Test score multiple adds")
    void testScoreMultipleAdds() {
        Score s = new Score();
        s.add(100);
        s.add(100);
        assertEquals(200, s.getTotal(), "Score should be 200 after adding 100 and 100 points");
    }
    
    @Test
    @DisplayName("Test score subtract")
    void testScoreSubtract() {
        Score s = new Score();
        s.add(100);
        s.subtract(50);
        assertEquals(50, s.getTotal(), "Score should be 50 after adding 100 and subtracting 50 points");

    }
    @Test
    @DisplayName("Test score is negative")
    void testScoreIsNegative() {
        Score s = new Score();
        s.subtract(50);
        assertEquals(true, s.isNegative(), "Score should be negative after subtracting 50 points from 0");
    }

    //crystals
    @Test
    @DisplayName("Test crystal collection increases score")
    void testCrystalCollectionIncreasesScore() {
        Score s = new Score();
        s.add(25); // Simulate collecting a crystal
        assertEquals(25, s.getTotal(), "Score should increase by 25 after collecting a crystal");
    }

    @Test
    @DisplayName("Test crystal position")
    void testCrystalPosition() {
        Point2 pos = new Point2(5,5);
        Crystal crystal = new Crystal(pos);
        assertEquals(pos, crystal.getPos(), "Crystal position should match the initialized pos");
    }

    // bonus sigil tests unit tests
    @Test
    @DisplayName("BonusSigil expires after duration")
    void bonusSigilExpires() {
        Point2 pos = new Point2(1, 1);
        BonusSigil sigil = new BonusSigil(pos, 3);
        assertFalse(sigil.tick(), "Sigil should not expire after 1 tick");
        assertFalse(sigil.tick(), "Sigil should expire after 2 ticks");
        assertTrue(sigil.tick(), "Sigil should expire after 3 ticks");   
    }

    @Test
    @DisplayName("Bonus sigil does not expire early")
    void bonusSigilNotExpired() {
        Point2 pos = new Point2(1, 1);
        BonusSigil sigil = new BonusSigil(pos, 3);
        assertFalse(sigil.tick(), "Sigil should not expire after 1 tick");
        assertFalse(sigil.tick(), "Sigil should expire after 2 ticks");
    }

    @Test
    @DisplayName("Test negative tick duration on BonusSigil")
    void bonusSigilNegativeDuration() {
        Point2 pos = new Point2(2,2);
        BonusSigil sigil = new BonusSigil(pos, -1);
        assertTrue(sigil.tick(), "Sigil with negative duration should expire immediately");
    }

    @Test
    @DisplayName("Test bonus sigil position")
    void bonusSigilPos() {
        Point2 pos = new Point2 (5,5);
        BonusSigil sigil = new BonusSigil(pos, 3);
        assertEquals(pos, sigil.getPos(), "BonusSigil position should match the initialized pos");
    }

    // bonus sigil integration testing
    
    // Tests interaction where witch collects sigil and score updates
    @Test
    @DisplayName("Test bonus collection w/score")
    public void testBonusSigil() {
        Game g = new Game();
        g.start();
        Point2 pos = g.getWitch().getPos();
        BonusSigil sigil = new BonusSigil(pos, 3);
        g.getBonusSigils().put(pos, sigil);
        int scoreBefore = g.getScore().getTotal();    
        g.step();
        assertEquals(scoreBefore + 200, g.getScore().getTotal(), "Score should increase by 200 after collecting BonusSigil");
        assertFalse(g.getBonusSigils().containsKey(pos), "BonusSigil should be removed from the game after collection");
    }    

    // tests that bonus sigil spawns as part of the game
    @Test
    @DisplayName("Bonus sigil spawns every x amount of ticks")
    public void testBonusSigilSpawn() {
        Game g = new Game();
        g.start();
        assertEquals(0, g.getBonusSigils().size());

        for (int i = 0; i < 100; i++) {
            g.step();
        }

        assertTrue(g.getBonusSigils().size() > 0, "BonusSigil should have spawned after 100 ticks");
    }

    // test that bonus sigil will not spawn on game elements
    @Test
    @DisplayName("Bonus Sigil check if spawned on blocked tiles or enemies")
    public void bonusSigilBlockTest() {
        Game g = new Game();
        g.start();
        for (int i = 0; i < 100; i++) {
            g.step();
        }

        for (Point2 p : g.getBonusSigils().keySet()) {
            assertFalse(g.getBoard().isBlocked(p), "Bonus sigil spawned on blocked tile");
            assertFalse(g.getCrystals().containsKey(p), "Bonus sigil spawned on crystal");
            assertFalse(g.getTraps().containsKey(p), "Bonus sigil spawned on trap");
        }
    }
    // Crystal Spawn Test
    @Test
    @DisplayName("Test crystal spawns")
    void gameSpawnsThreeCrystals() {
        Game g = new Game();
        g.start();

        // check if amount of crystals spawned = 7
        assertEquals(7, g.getCrystals().size(), "Game should spawn exactly 3 crystals.");
    }

    // Collecting crystal add score test
    @Test
    @DisplayName("Test when collecting crystal adds score")
    void collectingCrystalAddsScore() {
        Game g = new Game();
        g.start();

        // Get crystal position
        Point2 crystalPos = g.getCrystals().keySet().iterator().next();

        // force witch onto tile
        g.getWitch().testSetPos(crystalPos);

        // check before and after score
        int scoreBefore = g.getScore().getTotal();
        g.step();

        // check
        assertEquals(scoreBefore + 100, g.getScore().getTotal(), "Collect a crystal should give +10 points");
        assertFalse(g.getCrystals().containsKey(crystalPos),"Crystal shoould be removed after collection");
    }

    // Traps reduce score
    @Test
    @DisplayName("Tests if traps reduce score")
    void TrapsSubtractScore() {
        Score score = new Score();
        score.add(500); // intial score

        // place trap at 2,2
        Point2 trapPos = new Point2(2, 2);
        DarkPoison trap = new DarkPoison(trapPos);

        // simulate player on trap
        Point2 playerPos = new Point2(2,2 );
        if (playerPos.equals(trap.getPos())) {
            score.subtract(50);
        }

        // check
        assertEquals(450,score.getTotal(), "Score should decrease by 50");
    }

    // Game does not allow win without crystals
    @Test
    @DisplayName("Cannot with without crystals")
    void CannotWinWithoutCrystals() {
        Game g = new Game();
        g.start();

        // put witch in position to simulate being on end gate
        g.getWitch().testSetPos(g.getBoard().getEndGate());
        g.step();

        // check
        assertFalse(g.isWon(),"Game should not allow win unless all crystals are collected");
    }

    //witch test
    @Test
    @DisplayName("Test if the witch is at its correct starting position")
    void testWitchStartsAtGivenPosition() {
        //creating a starting position for the witch
        Point2 start = new Point2(3, 4);

        // create a witch at that starting point
        Witch witch = new Witch(start);

        //now we check the x and y coordinates
        assertEquals(3, witch.getPos().x, "Witch X position should match the actual starting position");
        assertEquals(4, witch.getPos().y, "Witch Y position should match the actual starting position");
    }

    //wizard spawn test
    @Test
    void testGameHasWizardsAfterStart() {
        Game g = new Game();
        g.start();

        //checks if wizards were spawned
        assertTrue(!g.getWizards().isEmpty(), "Game should have at least one wizard after start");
    }

    @Test
    @DisplayName("Tests to see if the wizards spawns on the board and not on walls")
    void testWizardSpawnsInsideBoardAndNotOnWall() {
        Game g = new Game();
        g.start();
        Board b = g.getBoard();

        //here we check each wizards spawn location
        for (Wizard w : g.getWizards()) {
            Point2 p = w.getPos();
            assertTrue(b.inBounds(p), "Wizard should spawn inside the board");
            assertFalse(b.isBlocked(p), "Wizard should not spawn on a wall");
        }
    }

    //fireball collision test
    @Test
    void testFireballHitReducesScore() {
        Game g = new Game();
        g.start();

        //for a test we manually place a witch on a tile
        Witch witch = g.getWitch();
        Point2 witchPos = new Point2(5, 5);
        witch.testSetPos(witchPos);

        //the fireball is placed to the west of the witch 
        // the fireball will move towards the witch on each tick
        Point2 fireballStart = new Point2(4, 5);
        Wizard.Fireball fireball = new Wizard.Fireball(fireballStart, Direction.EAST);
        g.getFireballs().add(fireball);
        int scoreBefore = g.getScore().getTotal();
        g.step();

        //the score should go down after a hit
        assertTrue(scoreBefore > g.getScore().getTotal(),"The score should decrease when the witch is hit by a fireball");
    }

    @Test
    void testFireballRemovedAfterHit() {
        Game g = new Game();
        g.start();

        //we place a fireball where the fireball will hit
        Witch witch = g.getWitch();
        Point2 witchPos = new Point2(5, 5);
        witch.testSetPos(witchPos);

        // fireball moves into witch
        Point2 fireballStart = new Point2(4, 5);
        Wizard.Fireball fireball = new Wizard.Fireball(fireballStart, Direction.EAST);
        g.getFireballs().add(fireball);
        
        //we trigger a collision
        g.step();

        //fireball should be removed after hitting
        assertFalse(g.getFireballs().contains(fireball),"The fireball should be removed once its hit the witch");
    }
}
