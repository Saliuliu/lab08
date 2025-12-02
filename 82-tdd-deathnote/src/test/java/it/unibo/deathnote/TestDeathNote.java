package it.unibo.deathnote;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import it.unibo.deathnote.api.DeathNote;
import it.unibo.deathnote.api.DeathNoteImpl;

class TestDeathNote {
    private DeathNote makeDN(){
        return new DeathNoteImpl();
    }
    @Test
    void invalidRuleNumber(){
        DeathNote dn = makeDN();

        Exception ex = assertThrows(IllegalArgumentException.class, () -> dn.getRule(0));
        assertNotNull(ex.getMessage());
        assertFalse(ex.getMessage().isBlank());
        assertFalse(ex.getMessage().isEmpty());

        Exception ex2 = assertThrows(IllegalArgumentException.class, () -> dn.getRule(-1));
        assertNotNull(ex2.getMessage());
        assertFalse(ex2.getMessage().isBlank());
        assertFalse(ex2.getMessage().isEmpty());
    }

    @Test
    void allRuleAreNotBlank(){
        DeathNote dn = makeDN();
        for (int i=1; i<=DeathNote.RULES.size(); i++){
            assertNotNull(dn.getRule(i));
            assertFalse(dn.getRule(i).isBlank());
        }
    }

    @Test
    void writeNameTest(){
        DeathNote dn = makeDN();
        String name = "Simone";
        assertFalse(dn.isNameWritten(name));
        dn.writeName(name);
        assertTrue(dn.isNameWritten(name));

        assertFalse(dn.isNameWritten("nicolo"));
        assertFalse(dn.isNameWritten(""));
    }

    @Test
    void deathCauseTimer() throws InterruptedException{
        DeathNote dn = makeDN();
        assertThrows(IllegalStateException.class, () -> dn.writeDeathCause("Plane crash"));
        dn.writeName("marco");
        assertEquals("heart attack",dn.getDeathCause("marco"));
        dn.writeName("matteo");
        assertTrue(dn.writeDeathCause("karting accident"));
        assertEquals("karting accident",dn.getDeathCause("matteo"));
        Thread.sleep(100);
        assertFalse(dn.writeDeathCause("car crash"));
        assertEquals("karting accident",dn.getDeathCause("matteo"));
    }

    @Test 
    void deathDeatailTimer() throws InterruptedException{
        DeathNote dn = makeDN();
        assertThrows(IllegalStateException.class, () -> dn.writeDetails("drink too much alcohol"));
        dn.writeName("Gianmarco");
        assertTrue(dn.writeDetails("ran for too long"));
        dn.writeName("Fabrizio");
        Thread.sleep(6100);
        assertFalse(dn.writeDetails("eat to much junk food"));
    }
}