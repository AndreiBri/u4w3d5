package u4w3d5;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;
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

            // CREAZIONE LIBRO
            Libro libro = new Libro(
                    "ISBN-001",
                    "Il Signore degli Anelli",
                    1954,
                    1200,
                    "Tolkien",
                    "Fantasy"
            );

            em.persist(libro);

            // CREAZIONE RIVISTA
            Rivista rivista = new Rivista(
                    "ISBN-002",
                    "National Geographic",
                    2024,
                    100,
                    Periodicita.MENSILE
            );

            em.persist(rivista);

            // CREAZIONE UTENTE
            Utente utente = new Utente(
                    "Mario",
                    "Rossi",
                    LocalDate.of(1990, 5, 10),
                    "TESS-001"
            );

            em.persist(utente);

            // CREAZIONE PRESTITO
            Prestito prestito = new Prestito(
                    utente,
                    libro,
                    LocalDate.now()
            );

            em.persist(prestito);

            tx.commit();

            System.out.println("DATI INSERITI CORRETTAMENTE!");

        } catch (Exception e) {
            tx.rollback();
            System.err.println("Errore durante la transazione:");
            System.err.println(e.getMessage());
        }

        em.close();
        emf.close();
    }


}
