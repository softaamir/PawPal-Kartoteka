import java.util.ArrayList;

import com.mongodb.client.MongoDatabase;
import org.bson.Document;
import com.mongodb.client.MongoCollection;

public class Main {
    //metoda za brojanje pasa po statusu
    public static int brojPremaStatusu(ArrayList<Dog> psi, String status) {
        int brStatus = 0;
        for (Dog pas : psi) {
            if (pas.getStatus().equals(status)) {
                brStatus++;
            }
        }
        return brStatus;
    }

    //metoda za brojanje pasa po velicini
    public static int brojPremaVelicini(ArrayList<Dog> psi, String velicina) {
        int brVelicina = 0;
        for (Dog pas : psi) {
            if (pas.getVelicina().equals(velicina)) {
                brVelicina++;
            }
        }
        return brVelicina;
    }

    public static void main(String[] args) {

        MongoDatabase baza = MongoDBConnection.getDatabase();

        MongoCollection<Document> kolekcija = baza.getCollection("kolekcija");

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

        //uvrstavanje pocetnih pasa u bazu
        if (kolekcija.countDocuments() == 0) {
            for (Dog pas : psi) {
                Document dokument = pas.toDocument();
                kolekcija.insertOne(dokument);
            }
        }

    }
}
