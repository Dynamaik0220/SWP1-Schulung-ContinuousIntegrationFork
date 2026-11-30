package uebung;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import org.junit.Test;

public class SchaltjahrTest {

    @Test
    public void testJahr2000IstSchaltjahr() {
        assertTrue(Schaltjahr.schaltjahrTest(2000));
    }

    @Test
    public void testJahr1960IstSchaltjahr() { //sollte True sein
        assertFalse(Schaltjahr.schaltjahrTest(1960));
    }

    @Test
    public void testJahr2025IstKeinSchaltjahr() {
        assertFalse(Schaltjahr.schaltjahrTest(2025));
    }

    @Test
    public void testJahr1967IstKeinSchaltjahr() {
        assertFalse(Schaltjahr.schaltjahrTest(1967));
    }

    @Test
    public void testJahr1590IstKeinSchaltjahr() { //sollte False sein
        assertTrue(Schaltjahr.schaltjahrTest(1590));
    }

    @Test
    public void testJahr1900IstKeinSchaltjahr() {
        assertFalse(Schaltjahr.schaltjahrTest(1900));
    }

    @Test
    public void testJahr1600IstSchaltjahr() {
        assertTrue(Schaltjahr.schaltjahrTest(1600));
    }
}
