package model;

public class Regista {

    private String codice;
    private String nome;
    private String cognome;
    private Nazionalita nazionalita;
    private Integer annoNascita;

    public Regista(String codice, String nome, String cognome, Nazionalita nazionalita, Integer annoNascita) {
        this.setCodice(codice);
        this.setNome(nome);
        this.setCognome(cognome);
        this.setNazionalita(nazionalita);
        this.setAnnoNascita(annoNascita);
    }

    public String getCodice() {
        return this.codice;
    }

    public void setCodice(String codice) {
        this.codice = codice;
    }


    public String getNome() {
        return this.nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }


    public String getCognome() {
        return this.cognome;
    }

    public void setCognome(String cognome) {
        this.cognome = cognome;
    }


    public Nazionalita getNazionalita() {
        return this.nazionalita;
    }

    public void setNazionalita(Nazionalita nazionalita) {
        this.nazionalita = nazionalita;
    }


    public Integer getAnnoNascita() {
        return this.annoNascita;
    }

    public void setAnnoNascita(Integer annoNascita) {
        this.annoNascita = annoNascita;
    }

    @Override
    public boolean equals(Object that){
        if (this == that){
            return true;
        }

        if (that == null || this.getClass()!=that.getClass()){
            return false;
        }

        Regista thatRegista = (Regista) that;
        return this.getCodice().equals(thatRegista.getCodice());
    }

    @Override
    public int hashCode(){
        return this.getCodice().hashCode();
    }

    @Override
    public String toString() {
        return "Regista{" +
                "codice='" + codice + '\'' +
                ", nome='" + nome + '\'' +
                ", cognome='" + cognome + '\'' +
                ", nazionalita=" + nazionalita +
                ", annoNascita=" + annoNascita +
                '}';
    }
}
