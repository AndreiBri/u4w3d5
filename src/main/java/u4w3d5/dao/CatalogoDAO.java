package u4w3d5.dao;

import jakarta.persistence.EntityManager;
import u4w3d5.entities.Catalogo;
import u4w3d5.entities.Libro;
import u4w3d5.entities.Prestito;

import java.util.List;

public class CatalogoDAO {

    private final EntityManager em;

    public CatalogoDAO(EntityManager em) {
        this.em = em;
    }

    // RICERCA ISBN
    public Catalogo findByIsbn(String isbn) {
        return em.createQuery(
                        "SELECT e FROM Catalogo e WHERE e.isbn = :isbn",
                        Catalogo.class
                ).setParameter("isbn", isbn)
                .getSingleResult();
    }

    // RICERCA PER TITOLO
    public List<Catalogo> findByTitolo(String titolo) {
        return em.createQuery(
                        "SELECT e FROM Catalogo e WHERE e.titolo LIKE :titolo",
                        Catalogo.class
                ).setParameter("titolo", "%" + titolo + "%")
                .getResultList();
    }

    //  RICERCA PER AUTORE
    public List<Libro> findByAutore(String autore) {
        return em.createQuery(
                        "SELECT l FROM Libro l WHERE l.autore = :autore",
                        Libro.class
                ).setParameter("autore", autore)
                .getResultList();
    }


    // RICERCA ELEMNTI IN  PRESTITI ATTIVI
    public List<Prestito> findPrestitiAttivi() {
        return em.createQuery(
                "SELECT p FROM Prestito p WHERE p.dataRestituzioneEffettiva IS NULL",
                Prestito.class
        ).getResultList();
    }

    // RICERCA PRESTITI SCADUTI
    public List<Prestito> findPrestitiScaduti() {
        return em.createQuery(
                "SELECT p FROM Prestito p " +
                        "WHERE p.dataRestituzionePrevista < CURRENT_DATE " +
                        "AND p.dataRestituzioneEffettiva IS NULL",
                Prestito.class
        ).getResultList();
    }
}