package u4w3d5.entities;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.UUID;

@Entity
@Table(name = "prestito")
public class Prestito {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne
    @JoinColumn(name = "tente_id", nullable = false)
    private Utente utente;

    @ManyToOne
    @JoinColumn(name = "catalogo_id")
    private Catalogo catalogo;

    @Column(name = "start_prest")
    private LocalDate dataInizio;

    @Column(name = "end_prest")
    private LocalDate dataRestituzionePrevista;

    @Column(name = "realend_prest")
    private LocalDate dataRestituzioneEffettiva;

    public Prestito() {

    }

    public Prestito(Utente utente, Catalogo catalogo, LocalDate dataInizio) {
        this.utente = utente;
        this.catalogo = catalogo;
        this.dataInizio = dataInizio;
        this.dataRestituzionePrevista = dataInizio.plusDays(30);
    }

    public LocalDate getDataRestituzioneEffettiva() {
        return dataRestituzioneEffettiva;
    }

    public UUID getId() {
        return id;
    }
}
