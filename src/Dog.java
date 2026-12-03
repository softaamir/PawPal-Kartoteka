public class Dog {
    //atributi psa
    private String ime;
    private int dob;
    private String pasmina;
    private String velicina;
    private String status;

    //konstruktor za postavljanje vrijednosti o psu
    public Dog(String ime, int dob, String pasmina, String velicina, String status) {
        setIme(ime);
        setDob(dob);
        setPasmina(pasmina);
        setVelicina(velicina);
        setStatus(status);
    }

    //getter metode za pristup podacima o psu
    public String getIme() {
        return ime;
    }

    public int getDob() {
        return dob;
    }

    public String getPasmina() {
        return pasmina;
    }

    public String getVelicina() {
        return velicina;
    }

    public String getStatus() {
        return status;
    }

    //setter metode za izmjene podataka o psu
    public void setIme(String ime) {
        this.ime = ime;
    }

    public void setDob(int dob) {
        if (dob >= 0 && dob < 50) {
            this.dob = dob;
        } else if (dob < 0) {
            System.out.println("Dob ne smije biti manja od 0");
        } else if (dob >= 50) {
            System.out.println("Dob mora biti manja od 50");
        }
    }

    public void setPasmina(String pasmina) {
        if (pasmina.length() >= 2 && 25 >= pasmina.length()) {
            this.pasmina = pasmina;
        } else {
            System.out.println("Neispravan unos");
        }
    }

    public void setVelicina(String velicina) {
        if (velicina.equals("Mali") || velicina.equals("Srednji") || velicina.equals("Veliki")) {
            this.velicina = velicina;
        } else {
            System.out.println("Neispravan unos");
        }
    }

    public void setStatus(String status) {
        if (status.equals("U skloništu") || status.equals("Udomljen") || status.equals("Na liječenju")) {
            this.status = status;
        } else {
            System.out.println("Neispravan unos");
        }
    }

    //ispis podataka o psu
    public void ispisKartona() {
        System.out.println("Ime: " + ime);
        System.out.println(("Dob: " + dob));
        System.out.println("Pasmina: " + pasmina);
        System.out.println("Velicina: " + velicina);
        System.out.println("Status: " + status);
    }
}