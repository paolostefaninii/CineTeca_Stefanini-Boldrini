package model;

public class Copia {

    private String codiceInventario;
    private Film film;
    private Supporto supporto;
    private StatoCopia stato;
    private Boolean eliminato;

    public Copia(String codiceInventario, Film film, Supporto supporto, StatoCopia stato, Boolean eliminato) {
        this.setCodiceInventario(codiceInventario);
        this.setFilm(film);
        this.setSupporto(supporto);
        this.setStato(stato);
        this.setEliminato(eliminato);
    }

    public String getCodiceInventario() {
        return this.codiceInventario;
    }

    public void setCodiceInventario(String codiceInventario) {
        this.codiceInventario = codiceInventario;
    }


    public Film getFilm() {
        return this.film;
    }

    public void setFilm(Film film) {
        this.film = film;
    }


    public Supporto getSupporto() {
        return this.supporto;
    }

    public void setSupporto(Supporto supporto) {
        this.supporto = supporto;
    }


    public StatoCopia getStato() {
        return this.stato;
    }

    public void setStato(StatoCopia stato) {
        this.stato = stato;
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

        if (that == null || this.getClass()!=that.getClass()){
            return false;
        }

        Copia thatCopia = (Copia) that;
        return this.getCodiceInventario().equals(thatCopia.getCodiceInventario());
    }

    @Override
    public int hashCode(){
        return this.getCodiceInventario().hashCode();
    }

    @Override
    public String toString() {
        return "Copia{" +
                "codiceInventario='" + codiceInventario + '\'' +
                ", film=" + (film!=null ? film.getCodice() : null) +
                ", supporto=" + supporto +
                ", stato=" + stato +
                ", eliminato=" + eliminato +
                '}';
    }
}
