class Car {

    String carNumber;
    String ownerName;

    Car(String carNumber, String ownerName) {
        this.carNumber = carNumber;
        this.ownerName = ownerName;
    }

    void displayCar() {
        System.out.println("Car Number: " + carNumber);
        System.out.println("Owner Name: " + ownerName);
    }
}