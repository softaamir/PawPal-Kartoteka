public class Main {
    public static void main(String[] args) {
        Dog pas1 = new Dog("Rex", 3, "Mješanac", "Srednji", "Udomljen");
        Dog pas2 = new Dog("Luna", 2, "Labrador", "Veliki", "U skloništu");

        //testiranje gettera i settera
        pas1.ispisKartona();
        pas2.ispisKartona();
        pas1.setDob(4);
        pas2.setStatus("Udomljen");
        System.out.println(pas1.getDob());
        System.out.println(pas2.getStatus());
        pas1.setDob(-5);
        pas2.setStatus("Test");
        System.out.println(pas1.getDob());
        System.out.println(pas2.getStatus());

    }
}
