// File: src/test/java/ca/sfu/cmpt276/g15/AppTest.java  
package ca.sfu.cmpt276.g15;

import java.net.URL;

import ca.sfu.cmpt276.g15.App;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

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
    @DisplayName("Stage opens upon start button click")
    
}
