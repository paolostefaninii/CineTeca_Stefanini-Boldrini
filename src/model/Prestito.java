package model;

import java.time.LocalDate;

public class Prestito {

    private String codice;
    private Copia copia;
    private Socio socio;
    private StatoPrestito stato;
    private LocalDate dataRichiesta;
    private LocalDate dataConsegna;
    private LocalDate dataScadenza;
    private LocalDate dataRestituzione;
    private Boolean rinnovato;

    public Prestito(String codice, Copia copia, Socio socio, StatoPrestito stato, LocalDate dataRichiesta, LocalDate dataConsegna, LocalDate dataScadenza, LocalDate dataRestituzione, Boolean rinnovato) {
        this.setCodice(codice);
        this.setCopia(copia);
        this.setSocio(socio);
        this.setStatoPrestito(stato);
        this.setDataRichiesta(dataRichiesta);
        this.setDataConsegna(dataConsegna);
        this.setDataScadenza(dataScadenza);
        this.setDataRestituzione(dataRestituzione);
        this.setRinnovato(rinnovato);
    }

    public String getCodice() {
        return this.codice;
    }

    public void setCodice(String codice) {
        this.codice = codice;
    }

    public Copia getCopia() {
        return this.copia;
    }

    public void setCopia(Copia copia) {
        this.copia = copia;
    }

    public Socio getSocio() {
        return this.socio;
    }

    public void setSocio(Socio socio) {
        this.socio = socio;
    }

    public StatoPrestito getStatoPrestito() {
        return this.stato;
    }

    public void setStatoPrestito(StatoPrestito stato) {
        this.stato = stato;
    }

    public LocalDate getDataRichiesta() {
        return this.dataRichiesta;
    }

    public void setDataRichiesta(LocalDate dataRichiesta) {
        this.dataRichiesta = dataRichiesta;
    }

    public LocalDate getDataConsegna() {
        return this.dataConsegna;
    }

    public void setDataConsegna(LocalDate dataConsegna) {
        this.dataConsegna = dataConsegna;
    }

    public LocalDate getDataScadenza() {
        return this.dataScadenza;
    }

    public void setDataScadenza(LocalDate dataScadenza) {
        this.dataScadenza = dataScadenza;
    }

    public LocalDate getDataRestituzione() {
        return this.dataRestituzione;
    }

    public void setDataRestituzione(LocalDate dataRestituzione) {
        this.dataRestituzione = dataRestituzione;
    }

    public Boolean isRinnovato() {
        return this.rinnovato;
    }

    public void setRinnovato(Boolean rinnovato) {
        this.rinnovato = rinnovato;
    }

    @Override
    public boolean equals(Object that){
        if (this == that){
            return true;
        }

        if (that==null || this.getClass() != that.getClass()){
            return false;
        }

        Prestito thatPrestito = (Prestito) that;
        return this.getCodice().equals(thatPrestito.getCodice());
    }

    @Override
    public int hashCode(){
        return this.getCodice().hashCode();
    }

    @Override
    public String toString() {
        return "Prestito{" +
                "codice='" + codice + '\'' +
                ", copia=" + copia.getCodiceInventario() +
                ", socio=" + socio.getTessera() +
                ", stato=" + stato +
                ", dataRichiesta=" + dataRichiesta +
                ", dataConsegna=" + dataConsegna +
                ", dataScadenza=" + dataScadenza +
                ", dataRestituzione=" + dataRestituzione +
                ", rinnovato=" + rinnovato +
                '}';
    }
}