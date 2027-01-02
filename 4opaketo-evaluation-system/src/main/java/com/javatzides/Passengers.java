package com.javatzides;

//--ΔΗΜΙΟΥΡΓΙΑ ΠΕΛΑΤΩΝ--
/*
 *Η κλάση Passengers δημιουργεί έναν πελάτη μέσω του κατασκευαστή.
 *Περιέχει επιπλέον μεθόδους get για τα στοιχεία του
*/
public class Passengers {

    private int passengerID;        //Κωδικός πελάτη
    private int originFloor;        //Όροφος προέλευσης
    private int destinationFloor;   //Όροφος προορισμού
    
    //Κατασκευαστής
    public Passengers(int passengerID, int originFloor, int destinationFloor) {
        this.passengerID = passengerID;
        this.originFloor = originFloor;
        this.destinationFloor = destinationFloor;
    }
     
    //getMethods
    public int getPassengerID() {
        return passengerID;
    }
    public int getOriginFloor() {
        return originFloor;
    }
    public int getDestinationFloor() {
        return destinationFloor;
    }
}
