
import java.util.Random;

public class Simulation {

    private Building building;
    private Random random;

    private int simulationTime;
    private int totalPassengers;
    private int createdPassengers;

    public Simulation() {
        building = new Building(5,2);
        random = new Random(42);

        simulationTime = 0;
        totalPassengers = 70;
        createdPassengers = 0;
    }

    public void start() {

        System.out.println("================================");
        System.out.println("ASANSOR BINA SIMULASYONU");
        System.out.println("================================");

        while (simulationTime < 200) {

            System.out.println(
                    "\n--- SIMULASYON ZAMANI: " +
                            simulationTime + " saniye ---");

            // Her 3 saniyede yeni yolcular gelebilir.
            if (simulationTime % 1 == 0 &&
                    createdPassengers < totalPassengers) {

                int passengerCount = random.nextInt(2) + 1;

                for (int i = 0; i < passengerCount &&
                        createdPassengers < totalPassengers; i++) {

                    createPassenger();
                }
            }

            building.update(simulationTime);

            simulationTime++;

            // Butun yolcular tasindiysa simulasyonu bitir.
            if (createdPassengers == totalPassengers &&
                    !building.hasWaitingPassengers() &&
                    !building.hasActiveElevators()) {

                break;
            }
        }

        System.out.println("\n================================");
        System.out.println(" SIMULASYON TAMAMLANDI");
        System.out.println("================================");

        building.displayBuildingInfo();

        System.out.println("\n=== PERFORMANS RAPORU ===");

        int completed = building.getTotalCompletedPassengers();
        int waitingTime = building.getTotalWaitingTime();
        int maxWaitingTime = building.getMaxWaitingTime();

        System.out.println("Olusturulan yolcu: " + createdPassengers);
        System.out.println("Tasinan toplam yolcu: " + completed);
        System.out.println("Toplam bekleme suresi: " + waitingTime);
        System.out.println(
                "En uzun bekleme suresi: " +
                        maxWaitingTime + " saniye.");
        if (completed > 0) {

            double averageWaitingTime = (double) waitingTime / completed;

            System.out.printf(
                    "Ortalama bekleme suresi: %.2f saniye%n",
                    averageWaitingTime);
        }
    }

    private void createPassenger() {

        int currentFloor = random.nextInt(5) + 1;
        int destinationFloor;

        do {
            destinationFloor = random.nextInt(5) + 1;
        } while (currentFloor == destinationFloor);

        Passenger passenger = new Passenger(
                currentFloor,
                destinationFloor,
                simulationTime);

        System.out.println("\nYENI YOLCU OLUSTU!");

        passenger.displayInfo();

        building.addPassenger(passenger);

        createdPassengers++;
    }
}
