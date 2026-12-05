import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.model.Filters;
import com.mongodb.client.model.Updates;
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
    private ArrayList<Dog> psi;

    public PawPalGUI() {
        ucitajTabelu();

        //postavljanje boja dugmadi
        dodajButton.setBackground(new Color(40, 125, 70));
        izmijeniButton.setBackground(new Color(50, 103, 173));
        obrisiButton.setBackground(new Color(181, 60, 60));
        udomiButton.setBackground(new Color(121, 80, 168));
        exportButton.setBackground(new Color(85, 85, 85));

        //postavljanje boje teksta
        dodajButton.setForeground(Color.WHITE);
        izmijeniButton.setForeground(Color.WHITE);
        obrisiButton.setForeground(Color.WHITE);
        udomiButton.setForeground(Color.WHITE);
        exportButton.setForeground(Color.WHITE);

        //dodavanje psa
        dodajButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    //preuzimanje podataka iz polja za unos
                    String ime = imeField.getText();
                    int dob = Integer.parseInt(dobField.getText());
                    String pasmina = pasminaField.getText();
                    String velicina = (String) velicinaCombo.getSelectedItem();
                    String status = (String) statusCombo.getSelectedItem();
                    double tezina = Double.parseDouble(tezinaField.getText());
                    String spol = (String) spolCombo.getSelectedItem();

                    if (ime.isBlank()) {
                        throw new IllegalArgumentException("Ime psa ne smije biti prazno");
                    }

                    Dog pas = new Dog(ime, dob, pasmina, velicina, status, tezina, spol);

                    //dodavanje novog psa u bazu
                    MongoDatabase baza = MongoDBConnection.getDatabase();
                    MongoCollection<Document> kolekcija = baza.getCollection("kolekcija");

                    Document dokument = pas.toDocument();
                    kolekcija.insertOne(dokument);

                    ucitajTabelu();

                    //praznjenje polja nakon uspjesnog dodavanja
                    imeField.setText("");
                    dobField.setText("");
                    pasminaField.setText("");
                    tezinaField.setText("");

                    JOptionPane.showMessageDialog(mainPanel, "Pas je uspjesno dodan!");

                } catch (NumberFormatException greska) {
                    JOptionPane.showMessageDialog(mainPanel, "Unesite ispravnu dob i tezinu!");
                } catch (IllegalArgumentException greska) {
                    JOptionPane.showMessageDialog(mainPanel, greska.getMessage());
                }
            }
        });

        //udomljavanje psa
        udomiButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int indeks = psiTable.getSelectedRow();

                //provjera da li je pas oznacen
                if (indeks == -1) {
                    JOptionPane.showMessageDialog(mainPanel, "Oznacite psa!");
                    return;
                }

                Dog pas = psi.get(indeks);

                if (pas.getStatus().equals("Udomljen")) {
                    JOptionPane.showMessageDialog(mainPanel, "Pas je vec udomljen!");
                    return;
                }

                //potvrda udomljavanja
                int potvrda = JOptionPane.showConfirmDialog(
                        mainPanel,
                        "Da li zelite udomiti psa " + pas.getIme() + "?",
                        "Potvrda udomljavanja",
                        JOptionPane.YES_NO_OPTION
                );

                if (potvrda == JOptionPane.YES_OPTION) {
                    MongoDatabase baza = MongoDBConnection.getDatabase();
                    MongoCollection<Document> kolekcija = baza.getCollection("kolekcija");

                    //promjena statusa oznacenog psa u bazi
                    kolekcija.updateOne(
                            Filters.eq("_id", pas.getId()),
                            Updates.set("status", "Udomljen")
                    );

                    ucitajTabelu();

                    JOptionPane.showMessageDialog(mainPanel, "Pas je uspjesno udomljen!");
                }
            }
        });

        //brisanje psa
        obrisiButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int indeks = psiTable.getSelectedRow();

                //provjera da li je pas oznacen
                if (indeks == -1) {
                    JOptionPane.showMessageDialog(mainPanel, "Oznacite psa!");
                    return;
                }

                Dog pas = psi.get(indeks);

                //potvrda brisanja
                int potvrda = JOptionPane.showConfirmDialog(
                        mainPanel,
                        "Da li zelite obrisati psa " + pas.getIme() + "?",
                        "Potvrda brisanja",
                        JOptionPane.YES_NO_OPTION
                );

                if (potvrda == JOptionPane.YES_OPTION) {
                    MongoDatabase baza = MongoDBConnection.getDatabase();
                    MongoCollection<Document> kolekcija = baza.getCollection("kolekcija");

                    //brisanje oznacenog psa iz baze
                    kolekcija.deleteOne(Filters.eq("_id", pas.getId()));

                    ucitajTabelu();

                    JOptionPane.showMessageDialog(mainPanel, "Pas je uspjesno obrisan!");
                }
            }
        });
    }

    public JPanel getMainPanel() {
        return mainPanel;
    }

    //popunjavanje tabele podacima iz baze
    public void ucitajTabelu() {
        DefaultTableModel model = new DefaultTableModel();

        model.addColumn("Ime");
        model.addColumn("Dob");
        model.addColumn("Pasmina");
        model.addColumn("Velicina");
        model.addColumn("Status");
        model.addColumn("Tezina");
        model.addColumn("Spol");

        psi = dohvatiPse();

        for (Dog pas : psi) {
            model.addRow(new Object[]{
                    pas.getIme(),
                    pas.getDob(),
                    pas.getPasmina(),
                    pas.getVelicina(),
                    pas.getStatus(),
                    pas.getTezina(),
                    pas.getSpol()
            });
        }

        psiTable.setModel(model);
    }

    //dohvatanje svih pasa iz MongoDB baze
    public ArrayList<Dog> dohvatiPse() {
        ArrayList<Dog> psi = new ArrayList<>();

        MongoDatabase baza = MongoDBConnection.getDatabase();
        MongoCollection<Document> kolekcija = baza.getCollection("kolekcija");

        //citanje dokumenata i pretvaranje u Dog objekte
        for (Document dokument : kolekcija.find()) {
            String ime = dokument.getString("ime");
            int dob = dokument.getInteger("dob");
            String pasmina = dokument.getString("pasmina");
            String velicina = dokument.getString("velicina");
            String status = dokument.getString("status");
            double tezina = dokument.getDouble("tezina");
            String spol = dokument.getString("spol");

            Dog pas = new Dog(ime, dob, pasmina, velicina, status, tezina, spol);
            pas.setId(dokument.getObjectId("_id"));
            psi.add(pas);
        }

        return psi;
    }
}