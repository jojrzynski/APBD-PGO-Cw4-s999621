class Tester extends Pracownik {
    private boolean czyAutomatyzujacy;
    private int liczbaScenariuszy;

    public Tester(String idPracownika, String imie, String nazwisko, double stawkaBazowa,
                  boolean czyAutomatyzujacy, int liczbaScenariuszy) {
        super(idPracownika, imie, nazwisko, stawkaBazowa);
        this.czyAutomatyzujacy = czyAutomatyzujacy;
        this.liczbaScenariuszy = liczbaScenariuszy;
    }

    public boolean isCzyAutomatyzujacy() {
        return czyAutomatyzujacy;
    }

    public int getLiczbaScenariuszy() {
        return liczbaScenariuszy;
    }

    @Override
    public double obliczKosztMiesieczny() {
        double premiaZaAutomatyzacje = czyAutomatyzujacy ? 1200.0 : 400.0;
        return getStawkaBazowa() + premiaZaAutomatyzacje + liczbaScenariuszy * 40.0;
    }

    @Override
    public String przedstawSie() {
        return "Jestem testerem: " + getImie() + " " + getNazwisko()
                + ". Specjalizacja: " + (czyAutomatyzujacy ? "testy automatyczne" : "testy manualne")
                + ", liczba scenariuszy: " + liczbaScenariuszy + ".";
    }

    public void uruchomRaportTestow() {
        System.out.println("Tester wygenerował raport dla " + liczbaScenariuszy + " scenariuszy testowych.");
    }

    @Override
    public String toString() {
        return "Tester{" +
                "idPracownika='" + pobierzIdPracownika() + '\'' +
                ", imie='" + getImie() + '\'' +
                ", nazwisko='" + getNazwisko() + '\'' +
                ", stawkaBazowa=" + getStawkaBazowa() +
                ", czyAutomatyzujacy=" + czyAutomatyzujacy +
                ", liczbaScenariuszy=" + liczbaScenariuszy +
                '}';
    }
}