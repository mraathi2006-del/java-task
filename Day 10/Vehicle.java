

class Vehicle {

    private String vehicleNumber;
    private String vehicleName;
    private double distance;
    private double fuel;

    private static int totalVehicles = 0;

    public Vehicle() {
        this.vehicleNumber = "";
        this.vehicleName = "";
        this.distance = 0;
        this.fuel = 0;
    }

    public Vehicle(String vehicleNumber) {
        this.vehicleNumber = vehicleNumber;
        this.vehicleName = "";
        this.distance = 0;
        this.fuel = 0;
        totalVehicles++;
    }

    
    public Vehicle(String vehicleNumber, String vehicleName) {
        this.vehicleNumber = vehicleNumber;
        this.vehicleName = vehicleName;
        this.distance = 0;
        this.fuel = 0;
        totalVehicles++;
    }

  
    public Vehicle(String vehicleNumber, String vehicleName,
                   double distance, double fuel) {

        this.vehicleNumber = vehicleNumber;
        this.vehicleName = vehicleName;
        this.distance = distance;
        this.fuel = fuel;
        totalVehicles++;
    }

   
    public double calculateMileage() {

        if (fuel > 0) {
            return distance / fuel;
        } else {
            return 0;
        }
    }

    public double calculateFuel() {

        if (distance > 0) {
            return (fuel / distance) * 100;
        } else {
            return 0;
        }
    }

    
    void display() {

        System.out.println("Vehicle Number: " + vehicleNumber);
        System.out.println("Vehicle Name: " + vehicleName);
        System.out.println("Distance: " + distance);
        System.out.println("Fuel: " + fuel);
        System.out.println("Mileage: " + calculateMileage() + " KM/L");
        System.out.println("Fuel per 100 KM: " + calculateFuel());
        
    }

  
    void displayTotalVehicles() {
        System.out.println("Total Vehicles: " + totalVehicles);
    }

    
    public static void main(String[] args) {

        Vehicle v1 = new Vehicle("TN01", "Car", 500, 40);
        Vehicle v2 = new Vehicle("TN02", "Bike", 300, 10);
        Vehicle v3 = new Vehicle("TN03", "Bus", 600, 100);
        Vehicle v4 = new Vehicle("TN04", "Truck", 400, 80);
        Vehicle v5 = new Vehicle("TN05", "Auto", 200, 8);

        Vehicle[] vehicles = {v1, v2, v3, v4, v5};

        Vehicle max = vehicles[0];
        Vehicle min = vehicles[0];

        for (int i = 1; i < vehicles.length; i++) {

            if (vehicles[i].calculateMileage() >
                max.calculateMileage()) {

                max = vehicles[i];
            }

            if (vehicles[i].calculateMileage() <
                min.calculateMileage()) {

                min = vehicles[i];
            }
        }

        System.out.println("VEHICLE MILEAGE REPORT");

        for (int i = 0; i < vehicles.length; i++) {
            vehicles[i].display();
        }

        System.out.println("MAXIMUM MILEAGE");
        System.out.println(max.vehicleName + " = "
                           + max.calculateMileage() + " KM/L");

        System.out.println("MINIMUM MILEAGE");
        System.out.println(min.vehicleName + " = "
                           + min.calculateMileage() + " KM/L");

        v1.displayTotalVehicles();
    }
}
