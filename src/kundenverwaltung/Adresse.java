package kundenverwaltung;

public class Adresse {
    private String strasse;
    private int plz;
    private String ort;

    public Adresse(String strasse, int plz, String ort) {
        this.strasse = strasse;
        this.plz = plz;
        this.ort = ort;
    }

    public String toString() {
        return strasse + ", " + plz + " " + ort;
    }

}
