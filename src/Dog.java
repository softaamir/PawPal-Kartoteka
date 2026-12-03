public class Dog {
    String ime; int dob; String pasmina; String velicina; String status;

    public Dog(String ime, int dob, String pasmina, String velicina, String status){
            this.ime = ime;
            this.dob = dob;
            this.pasmina = pasmina;
            this.velicina = velicina;
            this.status = status;
    }

    public void ispisKartona(){
        System.out.println("Ime: " + ime);
        System.out.println(("Dob: " + dob));
        System.out.println("Pasmina: " + pasmina);
        System.out.println("Velicina: " + velicina);
        System.out.println("Status: " + status);
    }
}
