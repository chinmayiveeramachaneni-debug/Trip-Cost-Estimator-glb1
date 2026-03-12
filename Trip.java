
import java.util.*;

class Trip {
    String name;
    String destination;
    int totalCost;

    Trip(String name, String destination, int totalCost) {
        this.name = name;
        this.destination = destination;
        this.totalCost = totalCost;
    }
}

public class Main {

    // CO1: Linear Search
    public static int searchDestination(String[] places, String key) {
        for (int i = 0; i < places.length; i++) {
            if (places[i].equalsIgnoreCase(key)) {
                return i;
            }
        }
        return -1;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // CO2: Array
        String[] destinations = {
            "Agra","Hyderabad","Goa","Mysore","Kerala","Jaipur",
            "Delhi","Manali","Paris","Dubai","Japan","Italy",
            "Singapore","New York","London","Thailand"
        };

        // CO4: HashMap
        HashMap<Integer,Integer> transportCost = new HashMap<>();
        transportCost.put(1,500);
        transportCost.put(2,800);
        transportCost.put(3,1200);
        transportCost.put(4,5000);

        // CO3: Queue
        Queue<Trip> tripQueue = new LinkedList<>();

        System.out.println("----- Trip Cost Estimator -----");

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Number of Travelers: ");
        int people = sc.nextInt();
        sc.nextLine();

        System.out.println("\nAvailable Destinations:");
        for(String d : destinations){
            System.out.println(d);
        }

        System.out.print("\nEnter Destination Name: ");
        String place = sc.nextLine();

        int index = searchDestination(destinations, place);

        if(index == -1){
            System.out.println("Destination not found");
            return;
        }

        System.out.println("\nSelect Transport Type:");
        System.out.println("1. Bus");
        System.out.println("2. Train");
        System.out.println("3. Car");
        System.out.println("4. Flight");

        int transportChoice = sc.nextInt();

        if(!transportCost.containsKey(transportChoice)){
            System.out.println("Invalid Transport Choice");
            return;
        }

        int costPerPerson = transportCost.get(transportChoice);

        System.out.print("\nEnter Number of Days: ");
        int days = sc.nextInt();

        System.out.print("Enter Hotel Cost Per Day: ");
        int hotel = sc.nextInt();

        System.out.print("Enter Food Cost Per Day: ");
        int food = sc.nextInt();

        int transport = people * costPerPerson;
        int hotelCost = days * hotel;
        int foodCost = days * food * people;

        int total = transport + hotelCost + foodCost;

        tripQueue.add(new Trip(name, place, total));

        System.out.println("\n----- Trip Summary -----");

        while(!tripQueue.isEmpty()){
            Trip t = tripQueue.poll();
            System.out.println("Name: " + t.name);
            System.out.println("Destination: " + t.destination);
            System.out.println("Total Trip Cost: ₹" + t.totalCost);
        }

        sc.close();
    }
}
