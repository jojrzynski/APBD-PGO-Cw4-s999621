import java.util.ArrayList;

class ZespolProjektowy {
    private String nazwaProjektu;
    private ArrayList<Pracownik> pracownicy;

    public ZespolProjektowy(String nazwaProjektu) {
        this.nazwaProjektu = nazwaProjektu;
        this.pracownicy = new ArrayList<>();
    }

    public void dodajPracownika(Pracownik pracownik) {
        pracownicy.add(pracownik);
    }

    public void wypiszSkladZespolu() {
        System.out.println("=== Skład zespołu projektu: " + nazwaProjektu + " ===");
        for (Pracownik pracownik : pracownicy) {
            System.out.println(pracownik.przedstawSie());
            System.out.println("Miesięczny koszt: " + pracownik.obliczKosztMiesieczny());
            System.out.println(pracownik);
            System.out.println("---");
        }
    }

    public double policzLacznyKoszt() {
        double suma = 0.0;
        for (Pracownik pracownik : pracownicy) {
            suma += pracownik.obliczKosztMiesieczny();
        }
        return suma;
    }

    public Pracownik znajdzPoId(String idPracownika) {
        for (Pracownik pracownik : pracownicy) {
            if (pracownik.pobierzIdPracownika().equals(idPracownika)) {
                return pracownik;
            }
        }
        return null;
    }

    public void wypiszTesterowAutomatyzujacych() {
        System.out.println("=== Testerzy automatyzujący ===");
        for (Pracownik pracownik : pracownicy) {
            if (pracownik instanceof Tester) {
                Tester tester = (Tester) pracownik;
                if (tester.isCzyAutomatyzujacy()) {
                    System.out.println(tester.przedstawSie());
                }
            }
        }
    }
}