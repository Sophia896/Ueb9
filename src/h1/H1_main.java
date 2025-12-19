package h1;

public class H1_main {

	public static void main(String[] args) {
	PrioListe liste = new PrioListe ();
	Patient A = new Patient ("A", 1);
	Patient B = new Patient ("B", 5);
	Patient C = new Patient ("C", 10);
	Patient D = new Patient ("D", 7);
	
	liste.addPatient(A);
	liste.addPatient (B);
	liste.addPatient (C);
	
	for (int i = 0; i< liste.myList.size(); i++) {
		System.out.print (liste.myList.get(i).getName()+ " Prio:" + liste.myList.get(i).getPrio()+ " ");
	}
	
	liste.addPatient
	(D);
	
	Patient next = liste.getNextPatient();
	System.out.println("Der nächste Patient ist "+ next.getName());
	
	
	
	int b = liste.getPosition(C);
	System.out.println("Position von C ist"+ b);
	

	}

}
