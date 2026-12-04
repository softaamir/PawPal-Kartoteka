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

        //uvrstavanje pocetnih pasa u bazu
        if (kolekcija.countDocuments() == 0) {
            for (Dog pas : psi) {
                Document dokument = pas.toDocument();
                kolekcija.insertOne(dokument);
            }
        }

        //citanje i ispis pasa iz baze
        ArrayList<Dog> psiIzBaze = new ArrayList<>();

        for (Document dokument : kolekcija.find()) {
            String ime = dokument.getString("ime");
            int dob = dokument.getInteger("dob");
            String pasmina = dokument.getString("pasmina");
            String velicina = dokument.getString("velicina");
            String status = dokument.getString("status");
            double tezina = dokument.getDouble("tezina");
            String spol = dokument.getString("spol");

            Dog pas = new Dog(ime, dob, pasmina, velicina, status, tezina, spol);

            psiIzBaze.add(pas);
            pas.ispisKartona();
            System.out.println("--------------------");
        }

        JFrame prozor = new JFrame("PawPal");
        PawPalGUI gui = new PawPalGUI();
        prozor.setContentPane(gui.getMainPanel());
        prozor.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        prozor.pack();
        prozor.setLocationRelativeTo(null);
        prozor.setVisible(true);
    }
}