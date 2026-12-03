import java.util.ArrayList;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;

public class Main {
    //metoda za brojanje pasa po statusu
    public static int brojPremaStatusu(ArrayList<Dog> psi, String status){
        int brStatus = 0;
        for (Dog pas : psi){
            if(pas.getStatus().equals(status)){
                brStatus++;
            }
        }
        return brStatus;
    }

    //metoda za brojanje pasa po velicini
    public static int brojPremaVelicini(ArrayList<Dog> psi, String velicina){
        int brVelicina = 0;
        for(Dog pas : psi){
            if(pas.getVelicina().equals(velicina)){
                brVelicina++;
            }
        }
        return brVelicina;
    }

    public static void main(String[] args) {

            //testiranje konekcije s bazom
            MongoDatabase baza = MongoDBConnection.getDatabase();
            baza.runCommand(new Document("ping", 1));
            System.out.println("uspjesno");

        //postavljanje pocetnih pasa
        Dog pas1 = new Dog("Rex", 3, "Mješanac", "Srednji", "Udomljen");
        Dog pas2 = new Dog("Luna", 2, "Labrador", "Veliki", "U skloništu");
        Dog pas3 = new Dog("Boris", 7, "Mješanac", "Srednji", "Udomljen");
        Dog pas4 = new Dog("Zara", 1, "Husky", "Veliki", "U skloništu");

        //kreiranje liste i dodavanje pocetnih pasa
        ArrayList<Dog> psi = new ArrayList<>();
        psi.add(pas1);
        psi.add(pas2);
        psi.add(pas3);
        psi.add(pas4);

        //ispis svih pasa iz liste
        for(Dog pas : psi){
            pas.ispisKartona();
            System.out.println();
        }

        //testiranja
        psi.get(1).setStatus("Udomljen");
        psi.remove(2);
        System.out.println("Trenutni broj pasa " +psi.size());
        for(Dog pas : psi){
            pas.ispisKartona();
            System.out.println();
        }
        //ispis statistike pasa
        System.out.println("U sklonistu " + brojPremaStatusu(psi, "U skloništu"));
        System.out.println("Na lijecenju " + brojPremaStatusu(psi, "Na liječenju"));
        System.out.println("Udomljen " + brojPremaStatusu(psi, "Udomljen"));
        System.out.println("Malih " + brojPremaVelicini(psi, "Mali"));
        System.out.println("Velikih " + brojPremaVelicini(psi, "Veliki"));
        System.out.println("Srednjih " + brojPremaVelicini(psi, "Srednji"));
    }
}
