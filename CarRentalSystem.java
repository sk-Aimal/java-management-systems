package ArrayList;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class CarRentalSystem {

    private List<Car> carList = new ArrayList<>();
    private Scanner scanner = new Scanner(System.in);
    private static final String FILE_NAME = "C:\\Users\\sadia\\eclipse-workspace\\Coursework2\\src\\ArrayList\\Cars";
    private static final String OUTPUT_FILE = "C:\\Users\\sadia\\eclipse-workspace\\Coursework2\\src\\ArrayList\\output";

    // Inner Car class
    class Car {
        private int carNum;
        private String carType;
        private float rentalPrice;
        private boolean hasGPS;
        private boolean hasSunroof;
        private String email;

        public Car(int carNum, String carType, float rentalPrice, boolean hasGPS, boolean hasSunroof, String email) {
            this.carNum = carNum;
            this.carType = carType;
            this.rentalPrice = rentalPrice;
            this.hasGPS = hasGPS;
            this.hasSunroof = hasSunroof;
            this.email = email;
        }

        public int getCarNum() {
            return carNum;
        }

        public String getCarType() {
            return carType;
        }

        public float getRentalPrice() {
            return rentalPrice;
        }

        public boolean isHasGPS() {
            return hasGPS;
        }

        public boolean isHasSunroof() {
            return hasSunroof;
        }

        public String getEmail() {
            return email;
        }

        public void setEmail(String email) {
            this.email = email;
        }

        @Override
        public String toString() {
            return carNum + " " + carType + " " + rentalPrice + " " + hasGPS + " " + hasSunroof + " " + email;
        }
    }

    // Method to load data from cars.txt
    public void loadData() {
        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(" ");
                int carNum = Integer.valueOf(parts[0]);
                String carType = parts[1];
                float rentalPrice = Float.valueOf(parts[2]);
                boolean hasGPS = Boolean.valueOf(parts[3]);
                boolean hasSunroof = Boolean.valueOf(parts[4]);
                String email = parts[5].equals("free") ? null : parts[5];
                carList.add(new Car(carNum, carType, rentalPrice, hasGPS, hasSunroof, email));
            }
        } catch (IOException e) {
            System.out.println("Error loading data: " + e.getMessage());
        }
    }

    // Method to save data to cars.txt
    public void saveData() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (Car car : carList) {
                bw.write(car.toString());
                bw.newLine();
            }
            System.out.println("Data saved successfully.");
        } catch (IOException e) {
            System.out.println("Error saving data: " + e.getMessage());
        }
    }

    // Method to write to output file
    public void writeToFile(String fileName, String content) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(fileName, true))) {
            bw.write(content);
            bw.newLine();
        } catch (IOException e) {
            System.out.println("Error writing to file: " + e.getMessage());
        }
    }

    // Method to validate input
    public boolean validateInput(String carType, float price, boolean hasGPS, boolean hasSunroof) {
        List<String> validCarTypes = List.of("Economy", "Compact", "Midsize", "Fullsize", "SUV");
        return validCarTypes.contains(carType) && price > 0;
    }

    // Method to rent a car
    public boolean rentCar(String email, String carType, float price, boolean hasGPS, boolean hasSunroof) {
        email = email.trim();
        carType = carType.trim().toLowerCase();

        if (email.isEmpty()) {
            String output = "Invalid email. Please provide a valid email address.";
            System.out.println(output);
            writeToFile(OUTPUT_FILE, output);
            return false;
        }

        for (Car car : carList) {
            String checkingCar = "Checking car: " + car.toString();
            System.out.println(checkingCar);
            writeToFile(OUTPUT_FILE, checkingCar);

            if (car.getCarType().equalsIgnoreCase(carType) && car.getRentalPrice() <= price &&
                car.isHasGPS() == hasGPS && car.isHasSunroof() == hasSunroof && car.getEmail() == null) {
                car.setEmail(email);
                String rentedCar = "Car rented: " + car.toString();
                System.out.println(rentedCar);
                writeToFile(OUTPUT_FILE, rentedCar);
                return true;
            }
        }
        String noCar = "No suitable car found for: " + email;
        System.out.println(noCar);
        writeToFile(OUTPUT_FILE, noCar);
        return false;
    }

    // Method to cancel a rental
    public boolean cancelRental(String email) {
        email = email.trim();
        
        for (Car car : carList) {
            if (email.equals(car.getEmail())) {
                car.setEmail(null);
                String output = "Rental canceled for: " + email;
                System.out.println(output);
                writeToFile(OUTPUT_FILE, output);
                return true;
            }
        }
        String noRental = "No rental found for the given email: " + email;
        System.out.println(noRental);
        writeToFile(OUTPUT_FILE, noRental);
        return false;
    }

    // Method to offer next best match
    public Car offerNextBestMatch(String carType, float price, boolean hasGPS, boolean hasSunroof) {
        carType = carType.trim().toLowerCase();
        
        Car bestMatch = null;
        int bestMatchScore = -1;
        for (Car car : carList) {
            if (car.getEmail() == null) {
                int score = 0;
                if (car.getCarType().equalsIgnoreCase(carType)) score++;
                if (car.getRentalPrice() <= price) score++;
                if (car.isHasGPS() == hasGPS) score++;
                if (car.isHasSunroof() == hasSunroof) score++;
                if (score > bestMatchScore) {
                    bestMatch = car;
                    bestMatchScore = score;
                }
            }
        }
        return bestMatch;
    }

    // Main menu method
    public void mainMenu() {
        String choice;
        do {
            String menu = "- - MAIN MENU - -\n" +
                          "1 - Rent Car\n" +
                          "2 - Cancel Rental\n" +
                          "3 - View Car Rentals\n" +
                          "Q - Quit\n" +
                          "Pick: ";
            System.out.print(menu);
            writeToFile(OUTPUT_FILE, menu);

            choice = scanner.nextLine().toUpperCase();

            switch (choice) {
                case "1":
                    System.out.println("Enter email:");
                    String email = scanner.nextLine().trim();
                    while (email.isEmpty()) {
                        System.out.println("Email cannot be empty. Enter email:");
                        email = scanner.nextLine().trim();
                    }
                    System.out.println("Enter car type (Economy, Compact, Midsize, Fullsize, SUV):");
                    String carType = scanner.nextLine().trim();
                    System.out.println("Enter maximum rental price:");
                    float price = scanner.nextFloat();
                    scanner.nextLine();
                    System.out.println("With GPS? (true/false):");
                    boolean hasGPS = scanner.nextBoolean();
                    System.out.println("With Sunroof? (true/false):");
                    boolean hasSunroof = scanner.nextBoolean();
                    scanner.nextLine();

                    if (validateInput(carType, price, hasGPS, hasSunroof)) {
                        if (rentCar(email, carType, price, hasGPS, hasSunroof)) {
                            String successMessage = "Car rented successfully!";
                            System.out.println(successMessage);
                            writeToFile(OUTPUT_FILE, successMessage);
                        } else {
                            String noCarMessage = "No suitable car found. Offering next best match...";
                            System.out.println(noCarMessage);
                            writeToFile(OUTPUT_FILE, noCarMessage);
                            Car bestMatch = offerNextBestMatch(carType, price, hasGPS, hasSunroof);
                            if (bestMatch != null) {
                                String bestMatchFound = "Best Match Found: " + bestMatch.toString();
                                System.out.println(bestMatchFound);
                                writeToFile(OUTPUT_FILE, bestMatchFound);
                            } else {
                                String noMatchFound = "No match found.";
                                System.out.println(noMatchFound);
                                writeToFile(OUTPUT_FILE, noMatchFound);
                            }
                        }
                    } else {
                        String invalidInput = "Invalid input. Please try again.";
                        System.out.println(invalidInput);
                        writeToFile(OUTPUT_FILE, invalidInput);
                    }
                    break;

                case "2":
                    System.out.println("Enter email to cancel rental:");
                    email = scanner.nextLine().trim();
                    if (cancelRental(email)) {
                      
                        System.out.println("Rental canceled successfully!");
                    } else {
                        System.out.println("No rental found for the given email.");
                    }
                    break;

                case "3":
                    System.out.println("Currently rented cars:");
                    for (Car car : carList) {
                        if (car.getEmail() != null) {
                            System.out.println(car.toString());
                        }
                    }
                    break;

                case "Q":
                    saveData();
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice. Please try again.");
                    break;
            }
        } while (!choice.equals("Q"));
    }

    // Main method
    public static void main(String[] args) {
        CarRentalSystem system = new CarRentalSystem();
        system.loadData();
        system.mainMenu();
    }
}
