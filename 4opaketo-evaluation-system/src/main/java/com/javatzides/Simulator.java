package com.javatzides;

import java.util.Random;
import java.util.ArrayList;
import java.util.List;

//---ΔΗΜΙΟΥΡΓΙΑ ΕΙΚΟΝΙΚΩΝ ΑΙΤΗΜΑΤΩΝ---
/*
  Δημιουργία εικονικών αιτημάτων (το πλήθος τους δίνεται από το 
  όρισμα numberOfRequests) με χρήση της κλάσης Passengers 
  και αποθήκευσή τους στη λίστα passengersRequests
 */
public class Simulator {

    private Random random = new Random();

    //Δημιουργία λίστας με αιτήματα για 100 ορόφους
    public List<Passengers> passengersRequests (int numberOfRequests, int floors) {

        List<Passengers>requests = new ArrayList<>();

        for (int i = 0; i < numberOfRequests; i++) {
            int originFloor = random.nextInt(floors + 1);
            int destinationFloor;
            /*Ο όροφος προορισμού και ο όροφος προέλευσης
             *πρέπει να είναι διαφορετικοί
             */
            do {
                destinationFloor = random.nextInt(floors + 1);
            } while (destinationFloor == originFloor);

            //Δημιουργία του πελάτη
            Passengers p = new Passengers(i, originFloor, destinationFloor);
            //Εισαγωγή του στη λίστα
            requests.add(p);
        }
        return requests;
    }
}
