public class Main {
    public static void main(String[] args) {
        Dog pas1 = new Dog();
        pas1.ime = "Rex"; pas1.dob = 3; pas1.pasmina = "Labrador"; pas1.velicina = "Veliki"; pas1.status = "Udomljen";
        Dog pas2 = new Dog();
        pas2.ime = "Cupi"; pas2.dob = 2; pas2.pasmina = "Pudlica"; pas2.velicina = "Mali"; pas2.status = "U sklonistu";
        pas1.ispisKartona();
        pas2.ispisKartona();
    }
}
