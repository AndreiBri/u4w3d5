package u4w3d5.entities;


import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.UUID;

@Entity
@Table(name = "utente")
public class Utente {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false)
    private String nome;

    @Column(nullable = false)
    private String cognome;

    @Column(name = "born_year", nullable = false)
    private LocalDate dataNascita;

    @Column(name = "num_tess", nullable = false, unique = true)
    private String numeroTessera;

    public Utente() {

    }

    public Utente(String nome, String cognome, LocalDate dataNascita, String numeroTessera) {
        this.nome = nome;
        this.cognome = cognome;
        this.dataNascita = dataNascita;
        this.numeroTessera = numeroTessera;
    }

    public UUID getId() {
        return id;
    }

    public String getNumeroTessera() {
        return numeroTessera;
    }
}
