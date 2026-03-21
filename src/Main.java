public class Main {

    public static void main(String[] args) {

        ParkingLot lot = new ParkingLot();

        Car c1 = new Car("KA01AB1234", "Bhumika");
        Car c2 = new Car("KA02CD5678", "Charan");

        lot.parkCar(c1);
        lot.parkCar(c2);

        lot.showCars();

        lot.removeCar("KA01AB1234");

        lot.showCars();


    }



}