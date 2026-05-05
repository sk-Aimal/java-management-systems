package tickets;

import java.io.File; // this package is used for file handling like reading or writing to a file
import java.io.FileNotFoundException;// This package is used to tell whether an attempt to open the file is denoted by a specific pathname has failed or not 
import java.io.FileWriter; // This package is used to write data in character form to file
import java.io.PrintWriter; //This package is used to write data in character form to an output file

import java.util.Scanner; // this class is used for user input and reading file content 
public class TicketsBooking {
    	    public static void main(String[] args) {
    	        Scanner console = new Scanner(System.in); // It is set up to receive input from the user.
    	        int attempts = 0;//It tracks the user’s attempts to enter details, a maximum of three.
    	        File file = new File("C:\\Users\\sadia\\eclipse-workspace\\Coursework\\src\\tickets\\ticket.txt"); //This file contains the details of the event.

    	        while (attempts < 3) { //This loop allows the user three attempts to enter their details.
    	            System.out.println("Hello user, do you want to add custom values? (y/n):"); //This prompts the user to select between custom values or the default values.
    	            String input = console.nextLine().trim(); //console.nextLine method reads an entire line of text provided by the user
    	            //trim removes any leading and whitespace from the input string, checking that the string does not have any unintended space. 
    	            //Trim is also useful where extra spaces can cause problems in the code
    	            //String input initialize an input which has the data type of string
    	            //This line is used in a console based application, if the programmer wants to read user input

    	            if (input.equalsIgnoreCase("Yes") || input.equalsIgnoreCase("Y")) { //This feature enables the user to input custom values.
    	                try {
    	                    // below code gets the custom input from the user
    	                    System.out.println("Enter the event class:");// if yes then user can choose the type of event they want
    	                    String eventClass = console.nextLine(); //The string describes the type of event, such as VIP, balcony, general admission, or regular.

    	                    System.out.println("Enter the ticket price:");//They can enter the prices they prefer.
    	                    double price = console.nextDouble(); //The price is represented as a double value, for example: 50.0, 100.0, etc.

    	                    System.out.println("Enter the number of bookings:");// Users can enter the number of bookings they wish to make.
    	                    int bookings = console.nextInt(); // The number of bookings are represented as an integer
    	                    console.nextLine(); // Use any remaining newline characters.
                             //console.nextLine() is used after reading the nextDouble() and nextInt() to consume any leftover newline character in the input buffer
    	                    // the below code calculates the custom revenue
    	                    double customRevenue = bookings * price; //The custom revenue is calculated by multiplying the number of bookings by the ticket price.
    	                    System.out.printf("Custom revenue is: %.2f%n", customRevenue); //This shows the total calculated revenue displayed with two decimal places.

    	                    //  the code below saves the event details to file
    	                    try (PrintWriter writer = new PrintWriter(new FileWriter(file))) { //this line initializes a printWriter object using a fileWriter to write to the file (ticket.txt).
    	                    	//fileWriter creates or reads the file for writing.If the file doesn't exist, it is created.
    	                    	//printWriter provides convenient way to write formatted the text to the file.
    	                    	//Print writer is used to save event details, including the event type, ticket price, and number of bookings.
    	                    	//try ensure that the writer resource is automatically closed after the block is executed.
    	                        writer.println("Event Class: " + eventClass); //writes event class information to the file.
    	                        //The phrase "Event Class: " indicates the type of data that is being recorded.
    	                        //Event class provided by the user.
    	                        //println appends the combined string ("Event Class: " + eventClass) to the file followed by a newline.
    	                        writer.println("Ticket Price: " + price);// writes the ticket price information to the file.
    	                      //The phrase "Ticket Price: " indicates the type of data that is being recorded.
    	                        //Ticket Price provided by the user.
    	                        //println appends the combined string ("Ticket Price: " + price) to the file followed by a newline.
    	                        writer.println("Number of Bookings: " + bookings);//writes the number of bookings to the file.
    	                        ////The phrase "Number of Bookings: " indicates the type of data that is being recorded.
    	                        //Number of Bookings provided by the user.
    	                        //println appends the combined string ("Number of Bookings: " + bookings) to the file followed by a newline.
    	                        System.out.println("Event details saved successfully."); // By entering this prompt the event details are saved and then prints a confimation message to the console.
    	                        //confims the user that the event details have been successfully written to the file.
    	                    } //After writing all lines to the file, the try-with-resources block effectively closes the PrintWriter, ensuring that the written data is properly flushed and saved while preventing any resource leaks. 
    	                    //This guarantees optimal performance and resource management.
    	                } catch (Exception e) {
    	                    System.out.println("Invalid input. Please try again.");
    	                    console.nextLine(); // Clear buffer in case of invalid input
    	                    
    	                }

    	            } else if (input.equalsIgnoreCase("No") || input.equalsIgnoreCase("N")) { // if the user selects 'n' then the default values are read from the file
    	                System.out.println("Reading default values from file:");

    	                if (file.exists()) { // if the file exists the file is opened with scanner
    	                    try (Scanner fileScanner = new Scanner(file)) { //opens the (file) for reading and initializes the scanner object to process its content.
    	                    	//Scanner fileScanner, a scanner instance is used to read text from the file.
    	                    	//new Scanner creates a scanner object linked with the file.
    	                    	
    	                        while (fileScanner.hasNextLine()) { //loops through the file until no line remains.
    	                        	//fileScanner.hasNextLine() is a method that checks whether the file has another line to read or not.
    	                        	
    	                            String line = fileScanner.nextLine(); // Reads the next line from the file and stores it in the line variable.
    	                            //fileScanner.nextLine() retrieves the next line of text from the file as a String.
    	                            System.out.println(line); //  it prints each line, preserving the format in the file
    	                        }
    	                    } catch (FileNotFoundException e) { //it handles the scenario where the program tries to access a file that does not exist or cannot be opened.
    	                    	//FileNotFoundException is thrown when the program attempts to open a file for reading or writing but the file is missing or inaccessible.
    	                    	// 'e' is a reference to the FileNotFoundException object that contains the details about the error.
    	                        System.out.println("File not found. Unable to read default values."); //provides the feedback to the user hwen file is not found.
    	                        //this message informs the user that the program couldn't locate the file (ticket.txt) needed to read default values.
    	                    }
    	                } else { // This statement specifies that alternate processing is to take place when the condition 
    	                    System.out.println("No default file exists. Please save data first."); // if the file does not exists, an error message is displayed
    	                }

    	            } else {
    	                System.out.println("Invalid input. Try again."); // if the user enter anything other 'y' or 'n', the program notifies the user and loops again
    	            }

    	            attempts++; // Incremented after each iteration to ensure the loop exits after 3 attempts
    	        }

    	        System.out.println("Attempts completed."); // After three attempts the program terminates
    	        console.close(); // and the scanner resource (console) is closed
    	    }
    	}

