import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.ArrayList;

import com.mongodb.client.MongoDatabase;
import com.mongodb.client.MongoCollection;
import org.bson.Document;


public class PawPalGUI {
    private JPanel unosPanel;
    private JTextField imeField;
    private JTextField dobField;
    private JTextField pasminaField;
    private JTextField tezinaField;
    private JComboBox velicinaCombo;
    private JComboBox spolCombo;
    private JComboBox statusCombo;
    private JButton dodajButton;
    private JButton exportButton;
    private JButton udomiButton;
    private JButton obrisiButton;
    private JButton izmijeniButton;
    private JPanel mainPanel;
    private JPanel dugmadPanel;
    private JTable psiTable;

    public PawPalGUI() {
        ucitajTabelu();
    }

    public JPanel getMainPanel() {
        return mainPanel;
    }

    public void ucitajTabelu() {
        DefaultTableModel model = new DefaultTableModel();
        model.addColumn("Ime");
        model.addColumn("Dob");
        model.addColumn("Pasmina");
        model.addColumn("Velicina");
        model.addColumn("Status");
        model.addColumn("Tezina");
        model.addColumn("Spol");
        ArrayList<Dog> psi = dohvatiPse();
        for (Dog pas : psi) {
            model.addRow(new Object[]{pas.getIme(), pas.getDob(), pas.getPasmina(), pas.getVelicina(), pas.getStatus(), pas.getTezina(), pas.getSpol()});
        }
        psiTable.setModel(model);
    }

    public ArrayList<Dog> dohvatiPse() {
        ArrayList<Dog> psi = new ArrayList<>();

        MongoDatabase baza = MongoDBConnection.getDatabase();
        MongoCollection<Document> kolekcija = baza.getCollection("kolekcija");
        for (Document dokument : kolekcija.find()) {
            String ime = dokument.getString("ime");
            int dob = dokument.getInteger("dob");
            String pasmina = dokument.getString("pasmina");
            String velicina = dokument.getString("velicina");
            String status = dokument.getString("status");
            double tezina = dokument.getDouble("tezina");
            String spol = dokument.getString("spol");

            Dog pas = new Dog(ime, dob, pasmina, velicina, status, tezina, spol);
            psi.add(pas);
        }
        return psi;
    }
}
