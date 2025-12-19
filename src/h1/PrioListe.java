package h1;

import java.util.ArrayList;

public class PrioListe {
    public ArrayList<Patient> myList;

    public PrioListe() {
        this.myList = new ArrayList<>();
    }

    public void addPatient(Patient p) {
        if (myList.isEmpty()) {
            myList.add(p);
            return;
        }

        boolean inserted = false;
        for (int i = 0; i < myList.size(); i++) {
            if (p.prio < myList.get(i).prio) {
                myList.add(i, p);
                inserted = true;
                break;
            }
        }

        if (!inserted) {
            myList.add(p);
        }
    }

    public Patient getNextPatient() {
        if (myList.isEmpty()) {
            return null;
        }
        Patient p = myList.get(0);
        myList.remove(0);
        return p;
    }

    public int getPosition(Patient p) {
        return myList.indexOf(p);
    }
}