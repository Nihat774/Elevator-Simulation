
import java.util.ArrayList;

public class Elevator {

    private int elevatorId;
    private int currentFloor;
    private int capacity;

    private ArrayList<Passenger> passengers;

    private int targetFloor;
    private int direction;
    private int state;

    private int completedPassengers;
    private int totalWaitingTime;
    private int maxWaitingTime;

    public Elevator(int elevatorId, int capacity) {
        this.elevatorId = elevatorId;
        this.currentFloor = 1;
        this.capacity = capacity;
        passengers = new ArrayList<>();

        targetFloor = 1;
        direction = 0;
        state = 0;

        completedPassengers = 0;
        totalWaitingTime = 0;
        maxWaitingTime = 0;
    }

    public boolean isAvailable() {
        return state == 0;
    }

    public int getMaxWaitingTime() {
        return maxWaitingTime;
    }

    // Birden fazla yolcuyu asansore atar.
    public void assignPassengers(ArrayList<Passenger> newPassengers) {

        if (isAvailable() && !newPassengers.isEmpty()) {

            passengers = new ArrayList<>(newPassengers);

            targetFloor = passengers.get(0).getCurrentFloor();

            direction = Integer.compare(
                    passengers.get(0).getDestinationFloor(),
                    targetFloor);

            state = 1;

            System.out.println(
                    "Asansor " + elevatorId +
                            " gorevlendirildi. Alinacak yolcu sayisi: " +
                            passengers.size());
        }
    }

    public void update(int currentTime) {

        if (state == 0) {
            return;
        }

        // Yolcularin bulundugu kata git.
        if (state == 1) {

            if (currentFloor < targetFloor) {
                currentFloor++;
            } else if (currentFloor > targetFloor) {
                currentFloor--;
            }

            if (currentFloor == targetFloor) {

                System.out.println(
                        "Asansor " + elevatorId +
                                ", " + currentFloor +
                                ". kata ulasti.");

                for (Passenger passenger : passengers) {

                    int waitingTime = currentTime - passenger.getArrivalTime();

                    passenger.setWaitingTime(waitingTime);

                    totalWaitingTime += waitingTime;

                    if (waitingTime > maxWaitingTime) {
                        maxWaitingTime = waitingTime;
                    }
                }

                System.out.println(
                        passengers.size() + " yolcu asansore bindi.");

                state = 2;
            }
        }

        // Yolculari hedef katlarina tasir.
        else if (state == 2) {

            currentFloor += direction;

            // Bu katta inecek yolculari indir.
            for (int i = passengers.size() - 1; i >= 0; i--) {

                Passenger passenger = passengers.get(i);

                if (passenger.getDestinationFloor() == currentFloor) {

                    System.out.println(
                            "Asansor " + elevatorId +
                                    ": Yolcu " + currentFloor +
                                    ". katta indi.");
                    completedPassengers++;

                    passengers.remove(i);
                }
            }

            // Tum yolcular indi mi?
            if (passengers.isEmpty()) {

                System.out.println(
                        "Asansor " + elevatorId +
                                " gorevini tamamladi.");

                state = 0;
                direction = 0;
            }
        }
    }

    public int getCurrentFloor() {
        return currentFloor;
    }

    public int getElevatorId() {
        return elevatorId;
    }

    public int getCapacity() {
        return capacity;
    }

    public int getState() {
        return state;
    }

    public int getCompletedPassengers() {
        return completedPassengers;
    }

    public int getTotalWaitingTime() {
        return totalWaitingTime;
    }

    public void displayInfo() {

        System.out.println("Asansor ID: " + elevatorId);
        System.out.println("Bulundugu kat: " + currentFloor);
        System.out.println("Kapasite: " + capacity);
        System.out.println("Icinde bulunan yolcu: " + passengers.size());

        if (state == 0) {
            System.out.println("Durum: Bos / Beklemede");
        } else if (state == 1) {
            System.out.println("Durum: Yolculari almaya gidiyor");
        } else {
            System.out.println("Durum: Yolculari tasiyor");
        }

        System.out.println(
                "Tasidiği toplam yolcu: " + completedPassengers);

        System.out.println(
                "Toplam yolcu bekleme suresi: " +
                        totalWaitingTime + " saniye");

        System.out.println(
                "En uzun yolcu bekleme suresi: " +
                        maxWaitingTime + " saniye");
    }
}
