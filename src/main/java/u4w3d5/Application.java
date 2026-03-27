package u4w3d5;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;
import u4w3d5.dao.CatalogoDAO;
import u4w3d5.entities.Libro;
import u4w3d5.entities.Prestito;
import u4w3d5.entities.Rivista;
import u4w3d5.entities.Utente;
import u4w3d5.enums.Periodicita;

import java.time.LocalDate;

public class Application {

    public static void main(String[] args) {

        EntityManagerFactory emf = Persistence.createEntityManagerFactory("u4w3d5");
        EntityManager em = emf.createEntityManager();
        EntityTransaction tx = em.getTransaction();

        try {
            tx.begin();

            // CREAZIONE LIBRI
            Libro libro = new Libro("ISBN-001", "Il Signore degli Anelli", 1954, 1200, "Tolkien", "Fantasy");
            Libro libro2 = new Libro("ISBN-002", "Harry Potter", 1997, 500, "Rowling", "Fantasy");
            Libro libro3 = new Libro("ISBN-003", "Dracula", 1897, 300, "Stoker", "Horror");
//
//            em.persist(libro);
//            em.persist(libro2);
//            em.persist(libro3);

            // CREAZIONE RIVISTA
            Rivista rivista = new Rivista("ISBN-010", "National Geographic", 2024, 100, Periodicita.MENSILE);

            //    em.persist(rivista);

            // CREAZIONE UTENTE
            Utente utente = new Utente(
                    "Mario",
                    "Rossi",
                    LocalDate.of(1990, 5, 10),
                    "TESS-001"
            );

            //   em.persist(utente);

            // CREAZIONE PRESTITO
            Prestito prestito = new Prestito(utente, libro, LocalDate.now());
            Prestito prestito1 = new Prestito(utente, libro2, LocalDate.now().minusDays(40));

            //   em.persist(prestito);
            //  em.persist(prestito1);

            tx.commit();

            System.out.println("\nDATI INSERITI CORRETTAMENTE!");

        } catch (Exception e) {
            tx.rollback();
            System.err.println("Errore durante la transazione:");
            System.err.println(e.getMessage());
        }

        CatalogoDAO dao = new CatalogoDAO(em);

        // RICERCA PER AUTORE
        dao.findByAutore("Tolkien")
                .forEach(l -> System.out.println("Libro: " + l.getTitolo()));

        // RICERCA PER ISBN
        System.out.println("ISBN search:");
        System.out.println(dao.findByIsbn("ISBN-001").getTitolo());

        // PRESTITI ATTIVI
        dao.findPrestitiAttivi()
                .forEach(p -> System.out.println("Prestito attivo ID: " + p.getId()));

        // RICERCA PRESTITI SCADUTI
        dao.findPrestitiScaduti()
                .forEach(p -> System.out.println("Prestito scaduto ID: " + p.getId()));

    }
}
