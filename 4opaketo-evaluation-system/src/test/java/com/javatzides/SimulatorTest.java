package com.javatzides;

import org.junit.Test;
import java.util.List;
import static org.junit.Assert.*;

//---ΚΛΑΣΗ TEST ΓΙΑ ΤΗΝ Simulator---
/* 
 *Η κλάση αυτή ελέγχει την κλάση Simulator τρέχοντας ένα τεστ
 *με 10 (μπορεί να αλλάξει) είκονικά αιτήματα αποθηκεύοντας τα στη λίστα myRequst
 *Στη συνέχεια ελέγχει αν τα αποτελέσματα είναι σωστά
 */
public class SimulatorTest {
    @Test
    public void testSimulator() {
        
        Simulator sim = new Simulator();

        //running a test for 10 passengers in 30 floors
        int floors = 30;
        int numberOfPassengers = 10;
        List<Passengers> myRequest = sim.passengersRequests(numberOfPassengers, floors);

        //--ΕΛΕΓΧΟΣ ΑΠΟΤΕΛΕΣΜΑΤΩΝ--
        /*
         *Ελέγχει ότι το πλήθος των αιτημάτων που δημιουργήθηκαν 
         *είναι σωστό
         */
        assertEquals(numberOfPassengers,myRequest.size());

        /*
        *Ελέγχει ότι το κάθε αίτημα που δημιουργήθηκε είναί σωστό
        *(έλεγχος ως προς τους ορόφους προέλευσης και προορισμού)
        */
        for (Passengers p : myRequest) {
            assertTrue(p.getOriginFloor() >= 0);
            assertTrue(p.getOriginFloor() < floors);
            assertTrue(p.getDestinationFloor() >= 0);
            assertTrue(p.getDestinationFloor() < floors);

            assertNotEquals(p.getOriginFloor(), p.getDestinationFloor());
        }
    }
}
