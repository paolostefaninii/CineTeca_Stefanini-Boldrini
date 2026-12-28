package model;

public class Film {

    private String codice;
    private String titolo;
    private Integer anno;
    private Integer durata;
    private Genere genere;
    private Regista regista;
    private String trama;
    private ClassificazionePerEta classificazionePerEta;
    private Boolean eliminato;

    public Film(String codice,String titolo, Integer anno, Integer durata, Genere genere, Regista regista, String trama, ClassificazionePerEta classificazionePerEta, Boolean eliminato){
        this.setCodice(codice);
        this.setTitolo(titolo);
        this.setAnno(anno);
        this.setDurata(durata);
        this.setGenere(genere);
        this.setRegista(regista);
        this.setTrama(trama);
        this.setClassificazionePerEta(classificazionePerEta);
        this.setEliminato(eliminato);
    }

    public String getCodice() {
        return this.codice;
    }

    public void setCodice(String codice) {
        this.codice = codice;
    }

    public String getTitolo() {
        return this.titolo;
    }

    public void setTitolo(String titolo) {
        this.titolo = titolo;
    }

    public Integer getAnno() {
        return this.anno;
    }

    public void setAnno(Integer anno) {
        this.anno = anno;
    }

    public Integer getDurata() {
        return this.durata;
    }

    public void setDurata(Integer durata) {
        this.durata = durata;
    }

    public Genere getGenere() {
        return this.genere;
    }

    public void setGenere(Genere genere) {
        this.genere = genere;
    }

    public Regista getRegista() {
        return this.regista;
    }

    public void setRegista(Regista regista) {
        this.regista = regista;
    }

    public String getTrama() {
        return this.trama;
    }

    public void setTrama(String trama) {
        this.trama = trama;
    }

    public ClassificazionePerEta getClassificazionePerEta() {
        return this.classificazionePerEta;
    }

    public void setClassificazionePerEta(ClassificazionePerEta classificazionePerEta) {
        this.classificazionePerEta = classificazionePerEta;
    }

    public Boolean isEliminato() {
        return this.eliminato;
    }

    public void setEliminato(Boolean eliminato) {
        this.eliminato = eliminato;
    }

    @Override
    public boolean equals(Object that){
        if (this == that){
            return true;
        }

        if (that == null || this.getClass() != that.getClass()){
            return false;
        }

        Film thatFilm = (Film) that;
        return this.getCodice().equals(thatFilm.getCodice());
    }

    @Override
    public int hashCode(){
        return this.getCodice().hashCode();
    }

    @Override
    public String toString() {
        return "Film{" +
                "codice='" + codice + '\'' +
                ", titolo='" + titolo + '\'' +
                ", anno=" + anno +
                ", durata=" + durata +
                ", genere=" + genere +
                ", regista=" + regista.getCodice() +
                ", trama='" + trama + '\'' +
                ", classificazionePerEta=" + classificazionePerEta +
                ", eliminato=" + eliminato +
                '}';
    }
}