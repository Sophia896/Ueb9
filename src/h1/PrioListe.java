package h1;

import java.util.ArrayList;

public class PrioListe {
	public ArrayList <Patient> myList = new ArrayList <>();
	
	public void addPatient (Patient p) {
		if (myList.isEmpty()) {
			myList.add(p);
			return;	
		}
		
		
		for (int i = 0; i < myList.size(); i++) {
			if (p.getPrio() < myList.get(i).getPrio()) {
				myList.add(i, p);
				return;
			}
	}
			
				myList.add(p);
			}
	
	public Patient getNextPatient() {
		if (myList.isEmpty()) {
			return null; }
		
		Patient first = myList.get(0);
		myList.remove(0);
		return first;
	}
	
	public int getPosition (Patient p)  {
		for (int i = 0; i < myList.size(); i++) {
			if (myList.get(i)== p) {
				return i;
			
			}
		}
		return -1;
	

}
}

