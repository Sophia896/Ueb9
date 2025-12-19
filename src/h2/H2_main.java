package h2;

import java.util.ArrayList;

public class H2_main {

	public static void main(String[] args) {
		Bus bus1 = new Bus();
		Bus bus2 = new Bus ();
		
		Passenger p1 = new Passenger ("Alice", 3, true);
		Passenger p2= new Passenger ("Bob", 5, false);
		Passenger p3= new Passenger ("Klara", 2, true);
		Passenger p4= new Passenger ("Paul", 4, false);
		
		bus1.enterBus(p1);
		bus1.enterBus(p2);
		bus1.enterBus(p3);
		
		System.out.println("Bus 1 am Anfang: ");
		printBus(bus1);
		
		Passenger[] boarding = {p4};
		bus1.nextStop(boarding);
		System.out.println("Bus 1 nach 1. Haltestelle");
		printBus(bus1);
		
		ArrayList<Passenger> removedPassengers = bus1.findPassengersWithoutTickets();
		System.out.println("Passagiere ohne Ticket steigen aus: Bus 1 danach:");
		for (Passenger p : removedPassengers) {
            System.out.println("Name: " + p.name + ", visited: " + p.visited + ", planned: " + p.planned + ", Ticket: " + p.ticket); }
		
		
		
		String [] transferNames= {"Klara", "Paul"};
		bus1.transferPassengers(bus2, transferNames);
		
		System.out.println("Bus 1 nach Umsteigen:");
		printBus(bus1);
		
		System.out.println("Bus 2 nach Umsteigen:");
		printBus(bus2);
		
		bus1.nextStop();
		System.out.println("Bus 1 nach weiterer Haltestelle");
		printBus(bus1);
		bus1.nextStop();
		System.out.println("Bus 1 nach weiterer Haltestelle");
		printBus(bus1);
		

	}
	public static void printBus(Bus bus) {
		for (Passenger p : bus.passengers) {
            System.out.println("Name: " + p.name + ", visited: " + p.visited + ", planned: " + p.planned + ", Ticket: " + p.ticket); }

}
}
