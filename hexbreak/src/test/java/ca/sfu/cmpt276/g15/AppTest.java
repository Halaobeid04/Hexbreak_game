// File: src/test/java/ca/sfu/cmpt276/g15/AppTest.java  
package ca.sfu.cmpt276.g15;

import java.net.URL;

import ca.sfu.cmpt276.g15.App;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import ca.sfu.cmpt276.g15.interact.BonusSigil;
import ca.sfu.cmpt276.g15.world.Point2;
import ca.sfu.cmpt276.g15.game.Game;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

/**
 * 
 * Why: fail fast if required asset isn't on classpath.
 */
class AppTest {

    @Test
    @DisplayName("Smoke: arithmetic sanity")
    void smoke() {
        assertTrue(1 + 1 == 2);
    }

    @Test
    @DisplayName("empty.png is on classpath")
    void emptyPngOnClasspath() {
        URL url = App.class.getResource("/ca/sfu/cmpt276/g15/resources/empty.png");
        assertNotNull(url, "Expected /ca/sfu/cmpt276/g15/resources/empty.png on classpath");
    }

    @Test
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
    @DisplayName("Test negative tick duration on BonusSigil")
    void bonusSigilNegativeDuration() {
        Point2 pos = new Point2(2,2);
        BonusSigil sigil = new BonusSigil(pos, -1);
        assertTrue(sigil.tick(), "Sigil with negative duration should expire immediately");
        }

}
