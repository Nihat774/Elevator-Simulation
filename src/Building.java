
import java.util.ArrayList;

public class Building {

    private int totalFloors;

    private Elevator elevator1;
    private Elevator elevator2;

    private ArrayList<Passenger> waitingPassengers;

    public Building(int totalFloors) {
        this(totalFloors, 2);
    }

    public Building(int totalFloors, int elevatorCount) {

        this.totalFloors = totalFloors;

        elevator1 = new Elevator(1, 4);

        if (elevatorCount == 2) {
            elevator2 = new Elevator(2, 4);
        } else {
            elevator2 = null;
        }

        waitingPassengers = new ArrayList<>();
    }

    // Yeni yolcu ekleme.
    public void addPassenger(Passenger passenger) {

        if (passenger.getCurrentFloor() < 1 ||
                passenger.getCurrentFloor() > totalFloors ||
                passenger.getDestinationFloor() < 1 ||
                passenger.getDestinationFloor() > totalFloors ||
                passenger.getCurrentFloor() == passenger.getDestinationFloor()) {

            System.out.println("Gecersiz yolcu talebi!");
            return;
        }

        waitingPassengers.add(passenger);

        System.out.println(
                "Yolcu " + passenger.getCurrentFloor() +
                        ". kattan " + passenger.getDestinationFloor() +
                        ". kata gitmek icin bekleme listesine eklendi.");
    }

    // Bekleyen yolculari uygun asansore atama.
    private void assignPassengers() {

        Elevator[] elevators = elevator2 == null
                ? new Elevator[] { elevator1 }
                : new Elevator[] { elevator1, elevator2 };

        for (Elevator elevator : elevators) {

            if (!elevator.isAvailable()) {
                continue;
            }

            if (waitingPassengers.isEmpty()) {
                return;
            }

            // En yakin yolcuyu bul.
            Passenger firstPassenger = null;
            int minDistance = Integer.MAX_VALUE;

            for (Passenger passenger : waitingPassengers) {

                int distance = Math.abs(
                        elevator.getCurrentFloor() -
                                passenger.getCurrentFloor());

                if (distance < minDistance) {
                    minDistance = distance;
                    firstPassenger = passenger;
                }
            }

            if (firstPassenger == null) {
                continue;
            }

            int pickupFloor = firstPassenger.getCurrentFloor();

            int passengerDirection = Integer.compare(
                    firstPassenger.getDestinationFloor(),
                    pickupFloor);

            ArrayList<Passenger> group = new ArrayList<>();

            // Ayni katta ve ayni yone giden yolculari topla.
            for (int i = 0; i < waitingPassengers.size(); i++) {

                Passenger passenger = waitingPassengers.get(i);

                int direction = Integer.compare(
                        passenger.getDestinationFloor(),
                        passenger.getCurrentFloor());

                if (passenger.getCurrentFloor() == pickupFloor &&
                        direction == passengerDirection &&
                        group.size() < elevator.getCapacity()) {

                    group.add(passenger);
                }
            }

            // Yolculari asansore ata.
            elevator.assignPassengers(group);

            waitingPassengers.removeAll(group);
        }
    }

    // Simulasyonun her saniyesinde calisir.
    public void update(int currentTime) {

        assignPassengers();

        elevator1.update(currentTime);

        if (elevator2 != null) {
            elevator2.update(currentTime);
        }
    }

    public boolean hasWaitingPassengers() {
        return !waitingPassengers.isEmpty();
    }

    public boolean hasActiveElevators() {
        return !elevator1.isAvailable() ||
                (elevator2 != null && !elevator2.isAvailable());
    }

    public int getTotalCompletedPassengers() {

        int total = elevator1.getCompletedPassengers();

        if (elevator2 != null) {
            total += elevator2.getCompletedPassengers();
        }

        return total;
    }

    public int getTotalWaitingTime() {

        int total = elevator1.getTotalWaitingTime();

        if (elevator2 != null) {
            total += elevator2.getTotalWaitingTime();
        }

        return total;
    }

    public int getMaxWaitingTime() {

        if (elevator2 == null) {
            return elevator1.getMaxWaitingTime();
        }

        return Math.max(
                elevator1.getMaxWaitingTime(),
                elevator2.getMaxWaitingTime());
    }

    public void displayBuildingInfo() {

        System.out.println("\n=== BINA DURUMU ===");

        System.out.println("Toplam kat: " + totalFloors);

        System.out.println("\n--- ASANSOR 1 ---");
        elevator1.displayInfo();

        if (elevator2 != null) {
            System.out.println("\n--- ASANSOR 2 ---");
            elevator2.displayInfo();
        }

        System.out.println(
                "\nBekleyen yolcu sayisi: " +
                        waitingPassengers.size());
    }
}
