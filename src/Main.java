public class Main {
    public static void main(String[] args) {
        //Dog pas1 = new Dog("Rex", 3, "Mješanac", "Srednji", "Udomljen");
        Dog pas2 = new Dog("Luna", 2, "Labrador", "Veliki", "U skloništu");

        //testiranje try catch i throw
        pas2.ispisKartona();
        try {
            Dog pas1 = new Dog("Rex", -4, "Mješanac", "Srednji", "Udomljen");
        } catch (IllegalArgumentException greska) {
            System.out.println(greska.getMessage());
        }
        try {
            pas2.setStatus("test");
        } catch (IllegalArgumentException greska) {
            System.out.println(greska.getMessage());
        }

    }
}
