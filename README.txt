Per evitare duplicazioni e garantire una struttura pulita e scalabile, ho scelto di utilizzare una gerarchia con una superclasse chiamata "Catalogo", contenente tutti gli attributi comuni, ovvero codice ISBN, titolo, anno di pubblicazione e numero di pagine.

Le entità "Libro" e "Rivista" estendono questa classe base, aggiungendo rispettivamente gli attributi specifici

Questa scelta consente di mantenere il modello normalizzato ed evita la duplicazione del campo ISBN, che rappresenta un attributo condiviso e univoco per tutti gli elementi del catalogo.

Il codice ISBN è stato definito come vincolo UNIQUE ma non come chiave primaria. Ho preferito utilizzare un identificativo (UUID) come chiave primaria per garantire maggiore flessibilità, scalabilità e indipendenza dai dati .

Per i prestiti ho introdotta l'entità "Prestito", che collega un utente a un elemento del catalogo. La relazione è M-1 sia verso Utente che verso Catalogo, in quanto un utente può effettuare più prestiti e un elemento può essere prestato più volte nel tempo.

La data di restituzione prevista non è inserita manualmente, ma viene calcolata automaticamente come 30 giorni successivi alla data di inizio prestito.

La tabella "Utente" contiene le informazioni anagrafiche e il numero di tessera, anch'esso univoco ma non utilizzato come chiave primaria.

Poi ho adottata la strategia di ereditarietà JOINED nel mapping JPA, che consente di mantenere separate le tabelle per Libro e Rivista pur condividendo una base comune, garantendo così coerenza .