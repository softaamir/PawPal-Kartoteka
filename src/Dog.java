import org.bson.Document;
import org.bson.types.ObjectId;

public class Dog {
        //atributi psa
        private String ime;
        private int dob;
        private String pasmina;
        private String velicina;
        private String status;
        private double tezina;
        private String spol;
        private ObjectId id;

        //konstruktor za postavljanje vrijednosti o psu
        public Dog(String ime, int dob, String pasmina, String velicina, String status, double tezina, String spol) {
            setIme(ime);
            setDob(dob);
            setPasmina(pasmina);
            setVelicina(velicina);
            setStatus(status);
            setTezina(tezina);
            setSpol(spol);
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
        public double getTezina() {
            return tezina;
        }
        public String getSpol() {
            return spol;
        }
        public ObjectId getId() { return id; }

        //setter metode za izmjene podataka o psu

        public void setId(ObjectId id) {
            this.id = id;
        }

        public void setIme(String ime) {
            this.ime = ime;
        }

        public void setDob(int dob) {
            if (dob >= 0 && dob < 50) {
                this.dob = dob;
            } else if (dob < 0) {
                throw new IllegalArgumentException("Dob ne smije biti manja od 0");
            } else if (dob >= 50) {
                throw new IllegalArgumentException("Dob mora biti manja od 50");
            }
        }

        public void setPasmina(String pasmina) {
            if (pasmina.length() >= 2 && 25 >= pasmina.length()) {
                this.pasmina = pasmina;
            } else {
                throw new IllegalArgumentException("Naziv pasmine mora biti izmedju 2 i 25 karaktera");
            }
        }

        public void setVelicina(String velicina) {
            if (velicina.equals("Mali") || velicina.equals("Srednji") || velicina.equals("Veliki")) {
                this.velicina = velicina;
            } else {
                throw new IllegalArgumentException("Neispravno unesena veličina psa");
            }
        }

        public void setStatus(String status) {
            if (status.equals("U skloništu") || status.equals("Udomljen") || status.equals("Na liječenju")) {
                this.status = status;
            } else {
                throw new IllegalArgumentException("Neispravno unesen status psa");
            }
        }

        public void setTezina(double tezina) {
            if (tezina > 0) {
                this.tezina = tezina;
            } else {
                throw new IllegalArgumentException("Težina mora biti veća od 0");
            }
        }

        public void setSpol(String spol) {
            if (spol.equals("Muški") || spol.equals("Ženski")) {
                this.spol = spol;
            } else {
                throw new IllegalArgumentException("Spol mora biti Muški ili Ženski");
            }
        }

        //ispis podataka o psu
        public void ispisKartona() {
            System.out.println("Ime: " + ime);
            System.out.println(("Dob: " + dob));
            System.out.println("Pasmina: " + pasmina);
            System.out.println("Velicina: " + velicina);
            System.out.println("Status: " + status);
            System.out.println("Tezina: " + tezina);
            System.out.println("Spol: " + spol);
        }

        //pretvaranje podataka o psu u dokument
        public Document toDocument(){
            Document dokument = new Document();
            dokument.append("ime", ime);
            dokument.append("dob", dob);
            dokument.append("pasmina", pasmina);
            dokument.append("velicina", velicina);
            dokument.append("status", status);
            dokument.append("tezina", tezina);
            dokument.append("spol", spol);

            return dokument;
        }
    }