PawPal Kartoteka je aplikacija za vođenje evidencije pasa u skloništu. Projekat je rađen u Javi, za grafički interfejs korišten je Java Swing, a za čuvanje podataka hostana MongoDB baza.

**Pokretanje aplikacije**

1. Preuzeti projekat sa GitHuba i otvoriti ga u IntelliJ IDEA
2. Dodati MONGODB_URI u Environment variables
3. Pokrenuti klasu Main

U projektu se koristi baza "PawPalDB" i kolekcija "kolekcija". Ako je kolekcija prazna kada se pokreće program, u nju se automatski dodaju četiri početna psa (Rex, Luna, Boris i Zara).

**Funkcionalnosti aplikacije**

- DODAVANJE (CREATE) – unijeti podatke o psu i kliknuti na dugme Dodaj. Ako neki od podataka nije ispravno unesen, prikazuje se greška
- PRIKAZ (READ) – kada se pokrene program učitavaju se svi psi iz baze i prikazuju u tabeli
- IZMJENA (UPDATE) – odabrati psa klikom na njega u tabeli, promijeniti podatke u poljima koja se sama popune za unos i kliknuti na Izmijeni
- BRISANJE (DELETE) – odabrati psa, kliknuti na Obriši i potvrditi brisanje
- UDOMLJAVANJE – klikom na dugme Udomi mijenja se status odabranog psa u Udomljen. Pas se ne briše iz baze nego mu se samo mijenja status
- STATISTIKA – ispod tabele se nalazi ukupan broj pasa, kao i broj pasa po statusu, veličini i spolu. Tabela i statistika se osvježavaju poslije svake promjene
- EXPORT – klikom na dugme Export kreira se "izvjestaj.txt" u kojem se nalaze podaci o svim psima i statistika. Svaki novi export ce overwriteati prošli
- DNEVNIK AKTIVNOSTI – u datoteku "aktivnosti.txt" upisuju se dodavanja, izmjene, brisanja i udomljavanja pasa, uz datum i vrijeme kada se promjene dese. Stare aktivnosti se ne brišu, nego se samo nove dodaju na njih

Obje .txt datoteke se nalaze u folderu aplikacije
