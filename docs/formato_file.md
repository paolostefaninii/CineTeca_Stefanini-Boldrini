# Regole comuni:
- Separatore scelto: ;

Il separatore se presente nei dati viene cambiato nel carattere U+037E

**Formato date:** YYYY-MM-DD (LocalDate di Java)



# File: film.txt

### COLONNE:

| codice | titolo | anno | durata | genere | regista | trama | classificazionePerEta |eliminato|
|---|---|---|---|---|---|---|---|---|

## Formato del file

- **Nome:** film.txt
- **Separatore:** ;

## Esempio
F-3;Harry Potter e la Pietra Filosofale;2001;152;FANTASY;R-13;Ragazzo mago...;TUTTI;false

# File: copie.txt
### COLONNE:
| codiceInventario | film | supporto | stato |eliminato|  
|---|---|---|---|---|

## Formato del file

- **Nome:** copie.txt
- **Separatore:** ;

## Esempio
C-5;F-3;DVD;PRENOTATA;false

# File: prestiti.txt
### COLONNE:
| codice | copia | socio | stato | dataRichiesta | dataConsegna|dataRestituzione|dataScadenza|rinnovato
|---|---|---|---|---|---|---|---|---|

## Formato del file

- **Nome:** prestiti.txt
- **Separatore:** ;

## Esempio
P-1;C-5;106967;RICHIESTO;2026-12-27;;;;false

# File: registi.txt
### COLONNE:
| codice | nome | cognome | nazionalita |  annoNascita |
|---|---|---|---|---|

## Formato del file

- **Nome:** registi.txt
- **Separatore:** ;

## Esempio
R-13;Chris;Columbus;USA;1958

# File: utenti.txt
### COLONNE:
| username | password | ruolo | tessera |  attivo
|---|---|---|---|---|

## Formato del file

- **Nome:** utenti.txt
- **Separatore:** ;

## Esempio
marcooo.rossi;a52d159f262b2c6ddb724a61840befc36eb30c88877a4030b65cbe86298449c9;SOCIO;106967;true

# File: soci.txt
### COLONNE:
| tessera | nome | cognome | email |  telefono | dataIscrizione | attivo|eliminato
|---|---|---|---|---|---|---|---|

## Formato del file

- **Nome:** soci.txt
- **Separatore:** ;

## Esempio
106967;Marco;Rossi;marco.rossi@gmail.com;3331591993;2026-11-23;true;false