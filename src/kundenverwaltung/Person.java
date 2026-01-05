package kundenverwaltung;

public abstract class Person {
    protected String name;
    protected Adresse adresse;
    protected double bisherigesBestellvolumen;
    protected  int anzahlBestellungen;

    public Person(String name, Adresse adresse) {
        this.name = name;
        this.adresse = adresse;
        this.bisherigesBestellvolumen = 0;
        this.anzahlBestellungen = 0;
    }

    public void ergaenzeBestellung(double betrag) {
        bisherigesBestellvolumen += betrag;
        anzahlBestellungen++;
    }

    public abstract boolean istPremiumkunde();

    public abstract double berechneWichtigkeit();

    public String getName() {
        return name;
    }
}
