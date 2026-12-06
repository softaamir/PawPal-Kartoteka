import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.model.Filters;
import com.mongodb.client.model.Updates;
import org.bson.Document;
import java.io.FileWriter;
import java.io.IOException;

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
    private JLabel statistikaLabel;
    private JPanel statistikaPanel;
    private JLabel ukupnoLabel;
    private JLabel statusLabel;
    private JLabel velicinaLabel;
    private JLabel spolLabel;
    private ArrayList<Dog> psi;

    public PawPalGUI() {
        ucitajTabelu();

        //boje teksta na dugmadima
        dodajButton.setForeground(new Color(40, 125, 70));
        izmijeniButton.setForeground(new Color(50, 103, 173));
        obrisiButton.setForeground(new Color(181, 60, 60));

        //dodavanje psa
        dodajButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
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

                    //pretvaranje objekta u dokument i upis u bazu
                    MongoDatabase baza = MongoDBConnection.getDatabase();
                    MongoCollection<Document> kolekcija = baza.getCollection("kolekcija");

                    Document dokument = pas.toDocument();
                    kolekcija.insertOne(dokument);
                    Main.zapisiAktivnost("Dodan pas: " + pas.getIme());
                    ucitajTabelu();

                    //praznjenje polja za unos sljedeceg psa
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

                if (indeks == -1) {
                    JOptionPane.showMessageDialog(mainPanel, "Oznacite psa!");
                    return;
                }

                Dog pas = psi.get(indeks);

                if (pas.getStatus().equals("Udomljen")) {
                    JOptionPane.showMessageDialog(mainPanel, "Pas je vec udomljen!");
                    return;
                }

                int potvrda = JOptionPane.showConfirmDialog(
                        mainPanel,
                        "Da li zelite udomiti psa " + pas.getIme() + "?",
                        "Potvrda udomljavanja",
                        JOptionPane.YES_NO_OPTION
                );

                if (potvrda == JOptionPane.YES_OPTION) {
                    MongoDatabase baza = MongoDBConnection.getDatabase();
                    MongoCollection<Document> kolekcija = baza.getCollection("kolekcija");

                    //mijenja se samo status psa, ostali podaci ostaju isti
                    kolekcija.updateOne(
                            Filters.eq("_id", pas.getId()),
                            Updates.set("status", "Udomljen")
                    );
                    Main.zapisiAktivnost("Udomljen pas: " + pas.getIme());
                    ucitajTabelu();

                    JOptionPane.showMessageDialog(mainPanel, "Pas je uspjesno udomljen!");
                }
            }
        });

        //brisanje psa
        obrisiButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                //isti nacin odabira psa kao kod udomljavanja
                int indeks = psiTable.getSelectedRow();

                if (indeks == -1) {
                    JOptionPane.showMessageDialog(mainPanel, "Oznacite psa!");
                    return;
                }

                Dog pas = psi.get(indeks);

                int potvrda = JOptionPane.showConfirmDialog(
                        mainPanel,
                        "Da li zelite obrisati psa " + pas.getIme() + "?",
                        "Potvrda brisanja",
                        JOptionPane.YES_NO_OPTION
                );

                if (potvrda == JOptionPane.YES_OPTION) {
                    MongoDatabase baza = MongoDBConnection.getDatabase();
                    MongoCollection<Document> kolekcija = baza.getCollection("kolekcija");

                    //brisanje psa prema njegovom ID-u
                    kolekcija.deleteOne(Filters.eq("_id", pas.getId()));
                    Main.zapisiAktivnost("Obrisan pas: "+ pas.getIme());
                    ucitajTabelu();

                    JOptionPane.showMessageDialog(mainPanel, "Pas je uspjesno obrisan!");
                }
            }
        });

        //klikom na psa u tabeli njegovi podaci se ucitavaju u polja
        psiTable.getSelectionModel().addListSelectionListener(new ListSelectionListener() {
            @Override
            public void valueChanged(ListSelectionEvent e) {
                int indeks = psiTable.getSelectedRow();

                if (indeks != -1) {
                    Dog pas = psi.get(indeks);
                    imeField.setText(pas.getIme());
                    dobField.setText(String.valueOf(pas.getDob()));
                    pasminaField.setText(pas.getPasmina());
                    tezinaField.setText(String.valueOf(pas.getTezina()));
                    velicinaCombo.setSelectedItem(pas.getVelicina());
                    statusCombo.setSelectedItem(pas.getStatus());
                    spolCombo.setSelectedItem(pas.getSpol());
                }
            }
        });

        //izmjena podataka o psu
        izmijeniButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int indeks = psiTable.getSelectedRow();

                if (indeks == -1) {
                    JOptionPane.showMessageDialog(mainPanel, "Oznacite psa!");
                    return;
                }
                Dog odabraniPas = psi.get(indeks);

                try {
                    //preuzimanje i provjera podataka kao kod dodavanja psa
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

                    MongoDatabase baza = MongoDBConnection.getDatabase();
                    MongoCollection<Document> kolekcija = baza.getCollection("kolekcija");

                    //koristi se ID prvobitno odabranog psa za izmjenu podataka
                    Document dokument = pas.toDocument();

                    kolekcija.updateOne(
                            Filters.eq("_id", odabraniPas.getId()),
                            new Document("$set", dokument)
                    );
                    Main.zapisiAktivnost("Izmijenjeni podaci o psu: "+ odabraniPas.getIme());
                    ucitajTabelu();

                    imeField.setText("");
                    dobField.setText("");
                    pasminaField.setText("");
                    tezinaField.setText("");

                    JOptionPane.showMessageDialog(mainPanel, "Podaci o psu su uspjesno izmijenjeni!");
                } catch (NumberFormatException greska) {
                    JOptionPane.showMessageDialog(mainPanel, "Unesite ispravnu dob i tezinu!");
                } catch (IllegalArgumentException greska) {
                    JOptionPane.showMessageDialog(mainPanel, greska.getMessage());
                }
            }
        });


//export izvjestaja

        exportButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    FileWriter writer = new FileWriter("izvjestaj.txt");
                    writer.write("STATISTIKA\n\n");
                    writer.write("UKUPNO: " + ukupnoLabel.getText() + "\n");
                    writer.write("PO STATUSU: " + statusLabel.getText() + "\n");
                    writer.write("PO VELIČINI: " + velicinaLabel.getText() + "\n");
                    writer.write("PO SPOLU: " + spolLabel.getText() + "\n");

                    writer.write("\nLista pasa:\n");
                    for (Dog pas : psi) {
                        writer.write(pas.getIme() +", " + pas.getDob() + ", "+ pas.getPasmina() + ", "+ pas.getVelicina() + ", " +pas.getStatus() + ", " + pas.getTezina() + " kg, " +pas.getSpol() + "\n");
                    }
                    writer.close();
                    JOptionPane.showMessageDialog(mainPanel, "Izvjestaj je uspjesno kreiran!");
                } catch (IOException greska) {JOptionPane.showMessageDialog(mainPanel, "Greska pri izvozu izvjestaja!");
                }
            }
        });}

    public JPanel getMainPanel() {
        return mainPanel;
    }

    //popunjavanje tabele, poziva se nakon svake izmjene u bazi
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
        osvjeziStatistiku();
    }

    //za statistiku koristim ranije napisane metode iz klase Main
    public void osvjeziStatistiku() {
        ukupnoLabel.setText(String.valueOf(psi.size()));

        statusLabel.setText("U skloništu: " + Main.brojPremaStatusu(psi, "U skloništu") + " | Udomljeni: " + Main.brojPremaStatusu(psi, "Udomljen") + " | Na liječenju: " + Main.brojPremaStatusu(psi, "Na liječenju"));

        velicinaLabel.setText("Mali: " + Main.brojPremaVelicini(psi, "Mali") + " | Srednji: " + Main.brojPremaVelicini(psi, "Srednji") + " | Veliki: " + Main.brojPremaVelicini(psi, "Veliki"));

        spolLabel.setText("Muški: " + Main.brojPremaSpolu(psi, "Muški") + " | Ženski: " + Main.brojPremaSpolu(psi, "Ženski"));
    }

    //dohvatanje svih pasa iz MongoDB baze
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

            //cuvanje ID-a koji treba za izmjenu i brisanje
            pas.setId(dokument.getObjectId("_id"));
            psi.add(pas);
        }

        return psi;
    }

}