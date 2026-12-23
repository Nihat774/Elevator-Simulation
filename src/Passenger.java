
public class Passenger {

    private int currentFloor;
    private int destinationFloor;
    private int arrivalTime;
    private int waitingTime;

    public Passenger(int currentFloor, int destinationFloor, int arrivalTime) {
        this.currentFloor = currentFloor;
        this.destinationFloor = destinationFloor;
        this.arrivalTime = arrivalTime;
        this.waitingTime = 0;
    }

    public int getCurrentFloor() {
        return currentFloor;
    }

    public int getDestinationFloor() {
        return destinationFloor;
    }

    public int getArrivalTime() {
        return arrivalTime;
    }

    public int getWaitingTime() {
        return waitingTime;
    }

    public void setWaitingTime(int waitingTime) {
        this.waitingTime = waitingTime;
    }

    public void displayInfo() {
        System.out.println(
            "Yolcu: " + currentFloor +
            ". kattan " + destinationFloor +
            ". kata gitmek istiyor. Gelis zamani: " +
            arrivalTime
        );
    }
}
