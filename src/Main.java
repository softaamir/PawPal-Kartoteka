import java.util.ArrayList;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;
import com.mongodb.client.MongoCollection;
import javax.swing.*;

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

    //metoda za brojanje pasa po spolu
    public static int brojPremaSpolu(ArrayList<Dog> psi, String spol) {
        int brSpol = 0;
        for (Dog pas : psi) {
            if (pas.getSpol().equals(spol)) {
                brSpol++;
            }
        }
        return brSpol;
    }

    public static void main(String[] args) {

        MongoDatabase baza = MongoDBConnection.getDatabase();

        MongoCollection<Document> kolekcija = baza.getCollection("kolekcija");

        //postavljanje pocetnih pasa
        Dog pas1 = new Dog("Rex", 3, "Mješanac", "Srednji", "Udomljen", 15.5, "Muški");
        Dog pas2 = new Dog("Luna", 2, "Labrador", "Veliki", "U skloništu", 28.0, "Ženski");
        Dog pas3 = new Dog("Boris", 7, "Mješanac", "Srednji", "Udomljen", 18.2, "Muški");
        Dog pas4 = new Dog("Zara", 1, "Husky", "Veliki", "U skloništu", 22.0, "Ženski");

        //kreiranje liste i dodavanje pocetnih pasa
        ArrayList<Dog> psi = new ArrayList<>();
        psi.add(pas1);
        psi.add(pas2);
        psi.add(pas3);
        psi.add(pas4);

        //dodavanje pocetnih pasa ako je baza prazna
        if (kolekcija.countDocuments() == 0) {
            for (Dog pas : psi) {
                Document dokument = pas.toDocument();
                kolekcija.insertOne(dokument);
            }
        }

        //kreiranje GUI prozora
        JFrame prozor = new JFrame("PawPal");
        PawPalGUI gui = new PawPalGUI();
        prozor.setContentPane(gui.getMainPanel());
        prozor.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        prozor.pack();
        prozor.setLocationRelativeTo(null);
        prozor.setVisible(true);
    }
}