package model;

import java.time.LocalDate;

public class Socio {

    private String tessera;
    private String nome;
    private String cognome;
    private String email;
    private String telefono;
    private LocalDate dataIscrizione;
    private boolean attivo;
    private boolean eliminato;

    public Socio(String tessera, String nome, String cognome, String email, String telefono, LocalDate dataIscrizione, boolean attivo, boolean eliminato) {
        this.setTessera(tessera);
        this.setNome(nome);
        this.setCognome(cognome);
        this.setEmail(email);
        this.setTelefono(telefono);
        this.setDataIscrizione(dataIscrizione);
        this.setAttivo(attivo);
        this.setEliminato(eliminato);
    }

    public String getTessera() {
        return this.tessera;
    }

    public void setTessera(String tessera) {
        this.tessera = tessera;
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

    public String getEmail() {
        return this.email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getTelefono() {
        return this.telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public LocalDate getDataIscrizione() {
        return this.dataIscrizione;
    }

    public void setDataIscrizione(LocalDate dataIscrizione) {
        this.dataIscrizione = dataIscrizione;
    }

    public boolean isAttivo() {
        return this.attivo;
    }

    public void setAttivo(boolean attivo) {
        this.attivo = attivo;
    }

    public boolean isEliminato() {
        return this.eliminato;
    }

    public void setEliminato(boolean eliminato) {
        this.eliminato = eliminato;
    }

    @Override
    public boolean equals(Object that){
        if (this == that){
            return true;
        }

        if (that == null || this.getClass()!=that.getClass()){
            return false;
        }

        Socio thatSocio = (Socio) that;
        return this.getTessera().equals(thatSocio.getTessera());
    }

    @Override
    public int hashCode(){
        return this.getTessera().hashCode();
    }

    @Override
    public String toString() {
        return "Socio{" +
                "tessera='" + tessera + '\'' +
                ", nome='" + nome + '\'' +
                ", cognome='" + cognome + '\'' +
                ", email='" + email + '\'' +
                ", telefono='" + telefono + '\'' +
                ", dataIscrizione=" + dataIscrizione +
                ", attivo=" + attivo +
                ", eliminato=" + eliminato +
                '}';
    }
}