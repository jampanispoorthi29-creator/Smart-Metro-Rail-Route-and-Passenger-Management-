
import java.util.Scanner;

public class MetroTicketSystemco2 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Passenger ID : ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Passenger Name : ");
        String name = sc.nextLine();

        System.out.print("Enter From Station : ");
        String from = sc.nextLine();

        System.out.print("Enter To Station : ");
        String to = sc.nextLine();

        System.out.println("\n----------- METRO TICKET -----------");

        System.out.println("\nPassenger ID : " + id);
        System.out.println("Passenger Name : " + name);

        System.out.println("\nFrom Station : " + from);
        System.out.println("To Station : " + to);

        // Automatic Ticket Status
        String status = "Confirmed";

        // Automatic Crowd Level
        String crowdLevel;

        if(to.equalsIgnoreCase("Ameerpet"))
            crowdLevel = "High";

        else if(to.equalsIgnoreCase("Miyapur"))
            crowdLevel = "Medium";

        else
            crowdLevel = "Low";

        System.out.println("\nTicket Status : " + status);

        System.out.println("Crowd Level : " + crowdLevel);

        if(crowdLevel.equals("High"))
            System.out.println("Suggestion : Use Alternate Entry Gate");

        else if(crowdLevel.equals("Medium"))
            System.out.println("Suggestion : Proceed Normally");

        else
            System.out.println("Suggestion : Fast Boarding Available");

        System.out.println("\n------------------------------------");
    }
}