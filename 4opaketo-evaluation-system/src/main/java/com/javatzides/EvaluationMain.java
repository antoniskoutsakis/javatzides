package com.javatzides;

import java.util.List;

//--ΒΑΣΙΚΗ ΚΛΑΣΗ ΤΟΥ ΣΥΣΤΗΜΑΤΟΣ ΑΞΙΟΛΟΓΗΣΗΣ
/*
 *Η EvaluationMain δίνει το πλήθος των εικονικών αιτημάτων στην Simulator,
 *όπου δημιουργούνται τα αιτήματα. Στη συνέχεια μέσω της RequestToCentral
 *στέλνονται στο Κεντρικό Σύστημα Ελέγχου από το οποίο λαμβάνουμε 
 *αποτελέσματα-πληροφορίες για τις μετρικές απόδοσεις
 */
public class EvaluationMain {
    public static void main(String[] args) {

        //Ζητάει το πλήθος των οροφων και των ανελκυστήρων
        ConfigCentral co = new ConfigCetral();
        //Για τη διεπαφή
        if (!co.getConfig()) {
            System.out.println("Αποτυχία λήψης στοιχείων");
        } else {
            int floors = co.getFloors();
            int elevators = co.getElevators();

            //Δημιουργία εικονικών αιτημάτων
            Simulator sim = new Simulator();
            int numberOfPassengers = 100;

            //Αν θέλω να αλλάζει το πλήθος των επιβατών (αιτημάτων):
            /* 
            Scanner sc = new Scanner(System.in);
            do {
                System.out.println("Πλήθος αιτημάτων;");
                try {
                    numberOfPassengers = sc.nextInt();
                    if (numberOfPassengers <= 0) {
                        System.out.println("Δώσε θετικό ακέραιο");
                    }
                } catch (InputMismatchException e) {
                    System.out.println("Δεν δόθηκε ακέραιος");
                    sc.nextLine();
                    numberOfPassengers = 0;
                }
            } while (numberOfPassengers <= 0);
            sc.close();
            */ 
            List<Passengers> ListOfPassengers = sim.passengerRequests(numberOfPassengers, floors);

            /*
            *Η οποία δίνει (λογικά) τη λίστα στην RequestToCentral απ'όπου
            *θα σταλούν στο κεντρικό σύστημα ελέγχου
            */
        } //end if
    }
}
