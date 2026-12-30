public class Main {
    public static void main(String[] args) {
        Car car = new Car("Toyota", 2020, 4, "petrol");
        Motorcycle motorcycle = new Motorcycle("Ural", 2018, true);
        Truck truck = new Truck("Volvo", 2022, 18.5, 3);
        Car spareCar = new Car("Kia", 2021, 4, "petrol"); // has no driver

        Driver aidar = new Driver("Aidar", "KZ123456");
        Driver dana = new Driver("Dana", "KZ654321");

        // One driver can be associated with several vehicles
        car.setDriver(aidar);
        motorcycle.setDriver(aidar);
        truck.setDriver(dana);

        Vehicle[] vehicles = {car, motorcycle, truck, spareCar};

        for (Vehicle vehicle : vehicles) {
            if (vehicle == null) {
                continue;
            }
            vehicle.startEngine();
            vehicle.displayInfo();
            vehicle.stopEngine();

            Driver driver = vehicle.getDriver();
            if (driver != null) {
                driver.displayDriverInfo();
            } else {
                System.out.println("Driver: not assigned");
            }
            System.out.println();
        }
    }
}