package kundenverwaltung;

import java.util.ArrayList;
public class KundenverwaltungsSystem {
    public static void main(String[] args) {
        ArrayList<Person> kunden = new ArrayList<>();

        Adresse a1 = new Adresse("Hauptstraße 1", 10115, "Berlin");
        Adresse a2 = new Adresse("Industrieweg", 20095, "Hamburg");

        NatuerlichePerson p1 = new NatuerlichePerson("Max Müller", a1, "m", "Herr");
        JuristischePerson f1 = new JuristischePerson("ACME GmbH", a2, "GmbH", true);

        p1.ergaenzeBestellung(6000);
        f1.ergaenzeBestellung(25000);

        kunden.add(p1);
        kunden.add(f1);

        for (Person p : kunden) {
            System.out.println(p.getName()
                + " | Premium: " + p.istPremiumkunde()
                + " | Wichtigkeit: " + p.berechneWichtigkeit());
        }
    }
}
