package hotel;

import java.util.*;
import java.io.*;
//made by Sadeem
/*
 * Hotel class is the main controller of the system
 * It reads hotel-related commands from an input file
 * manages hotel units, guests, and reservations
 * and writes execution results to an output file
 */
public class Hotel {

    // Lists used to store system data
    private static ArrayList<guest> guests = new ArrayList<>();
    private static ArrayList<reservation> reservations = new ArrayList<>();
    private static ArrayList<hotelUnit> unites = new ArrayList<>();

    public static void main(String[] args) throws FileNotFoundException {

        // Variables used while reading input commands
        int no, i, id, NumberOfRoom, NumberOfBathrooms;
        double price, age;
        String Type, fname, lname;
        char gender;

        // Opening input file
        File inputFile = new File("inpuh.txt");
        if (!inputFile.exists()) {
            System.out.println("Input file does not exist.");
            System.exit(0);
        }

        // Opening output file
        File outputFile = new File("oou.txt");

        Scanner input = new Scanner(inputFile);
        PrintWriter output = new PrintWriter(outputFile);

        String command;

        // Processing commands until Quit is reached
        do {
            command = input.next();

            // Command: Add_Room
            // Adds one or more rooms to the hotel system
            if (command.equalsIgnoreCase("Add_Room")) {
                no = input.nextInt();
                i = 0;
                while (i < no) {
                    id = input.nextInt();
                    price = input.nextDouble();
                    Type = input.next();
                    unites.add(new Rom(id, price, Type));
                    output.println("Room with ID (" + id + ") was added successfully");
                    i++;
                }
            }

            // Command: Add_Suite
            // Adds one or more suites to the hotel system
            else if (command.equalsIgnoreCase("Add_Suite")) {
                no = input.nextInt();
                i = 0;
                while (i < no) {
                    id = input.nextInt();
                    price = input.nextDouble();
                    NumberOfRoom = input.nextInt();
                    NumberOfBathrooms = input.nextInt();
                    unites.add(new suit(id, price, NumberOfRoom, NumberOfBathrooms));
                    output.println("Suite with ID (" + id + ") was added successfully");
                    i++;
                }
            }

            // Command: Add_Guest
            // Registers guests and stores their personal information
            else if (command.equalsIgnoreCase("Add_Guest")) {
                int gNum = input.nextInt();
                int m = 0;
                while (m < gNum) {
                    fname = input.next();
                    lname = input.next();
                    String gen = input.next();
                    gender = gen.equalsIgnoreCase("male") ? 'm' : 'f';
                    id = input.nextInt();
                    age = input.nextInt();
                    guests.add(new guest(fname, lname, gender, id, age));
                    m++;
                }
            }

            // Command: Assign_Guest_HotelUnite
            // Creates a reservation by assigning a guest to a hotel unit
            else if (command.equalsIgnoreCase("Assign_Guest_HotelUnite")) {
                int rNum = input.nextInt();
                int k = 0;
                while (k < rNum) {
                    int resID = input.nextInt();
                    int unitID = input.nextInt();
                    int guestID = input.nextInt();

                    int unitIndex = searchHotelUnite(unitID);
                    int guestIndex = searchGuest(guestID);

                    if (unitIndex != -1 && guestIndex != -1) {
                        hotelUnit unit = unites.get(unitIndex);
                        guest g = guests.get(guestIndex);
                        
                        reservations.add(new reservation(resID, unit, g));
                        unit.setAvailable(false);
                        output.println("Reservation (" + resID + ") added successfully");
                    } else {
                        output.println("Room unit or guest does not exist");
                    }
                    k++;
                }
            }

            // Command: Print_Vacant_Room
            // Displays all available rooms (excluding suites)
            else if (command.equalsIgnoreCase("Print_Vacant_Room")) {
                for (int n = 0; n < unites.size(); n++) {
                    if (unites.get(n) instanceof Rom && unites.get(n).isAvailable()) {
                        output.println("Room with ID " + unites.get(n).getId() + " is available");
                    }
                }
            }

        } while (!command.equalsIgnoreCase("Quit"));

        // Closing message
        output.println("\nThank you for using KAU Hotel System");

        output.flush();
        input.close();
        output.close();
    }

    // Searches for a guest by ID and returns its index
    public static int searchGuest(int id) {
        for (int i = 0; i < guests.size(); i++) {
            if (guests.get(i).getID() == id) {
                return i;
            }
        }
        return -1;
    }

    // Searches for a hotel unit by ID and returns its index
    public static int searchHotelUnite(int id) {
        for (int i = 0; i < unites.size(); i++) {
            if (unites.get(i).getId() == id) {
                return i;
            }
        }
        return -1;
    }
}
