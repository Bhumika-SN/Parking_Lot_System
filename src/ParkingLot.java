import java.util.ArrayList;

class ParkingLot {

    ArrayList<Car> cars = new ArrayList<>();

    void parkCar(Car car) {
        cars.add(car);
        System.out.println("Car parked successfully.");
    }

    void showCars() {
        System.out.println("\nCars in Parking Lot:");

        for (Car c : cars) {
            System.out.println("Car Number: " + c.carNumber + " | Owner: " + c.ownerName);
        }
    }

    void removeCar(String carNumber) {

        for (Car c : cars) {

            if (c.carNumber.equals(carNumber)) {
                cars.remove(c);
                System.out.println("Car removed from parking.");
                return;
            }
        }

        System.out.println("Car not found.");
    }
}