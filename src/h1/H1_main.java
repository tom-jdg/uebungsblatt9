package h1;

public class H1_main {
    public static void main(String[] args) {
        PrioListe liste = new PrioListe();
        Patient p1 = new Patient("A", 1);
        Patient p2 = new Patient("B", 10);
        Patient p3 = new Patient("C", 5);

        liste.addPatient(p1);
        liste.addPatient(p2);
        liste.addPatient(p3);

        System.out.println(liste.getPosition(p3));
        
        Patient next = liste.getNextPatient();
        System.out.println(next.name);
    }
}