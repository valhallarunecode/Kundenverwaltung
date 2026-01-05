package kundenverwaltung;

public class NatuerlichePerson extends Person{
    private String geschlecht;
    private String anrede;

    public NatuerlichePerson(String name, Adresse adresse,String geschlecht, String anrede) {
        super(name, adresse);
        this.geschlecht = geschlecht;
        this.anrede = anrede;
    }

    public void rueckgabe(double betrag) {
        bisherigesBestellvolumen -= betrag;
    }

    @Override
    public boolean istPremiumkunde() {
        return bisherigesBestellvolumen > 5000;
    }

    @Override
    public double berechneWichtigkeit() {
        return bisherigesBestellvolumen * 0.8 + anzahlBestellungen * 10;
    }
}
