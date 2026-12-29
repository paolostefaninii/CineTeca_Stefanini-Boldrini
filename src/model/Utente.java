package model;

public class Utente {

    private String username;
    private String password;
    private Ruolo ruolo;
    private String tessera;
    private Boolean attivo;

    public Utente(String username, String password, Ruolo ruolo, String tessera, Boolean attivo) {
        this.setUsername(username);
        this.setPassword(password);
        this.setRuolo(ruolo);
        this.setTessera(tessera);
        this.setAttivo(attivo);
    }

    public String getUsername() {
        return this.username;
    }

    public void setUsername(String username) {
        this.username = username;
    }


    public String getPassword() {
        return this.password;
    }

    public void setPassword(String password) {
        this.password = password;
    }


    public Ruolo getRuolo() {
        return this.ruolo;
    }

    public void setRuolo(Ruolo ruolo) {
        this.ruolo = ruolo;
    }


    public String getTessera() {
        return this.tessera;
    }

    public void setTessera(String tessera) {
        this.tessera = tessera;
    }


    public Boolean isAttivo() {
        return this.attivo;
    }

    public void setAttivo(Boolean attivo) {
        this.attivo = attivo;
    }

    @Override
    public boolean equals(Object that){
        if (this == that){
            return true;
        }

        if (that == null || this.getClass()!=that.getClass()){
            return false;
        }

        Utente thatUtente = (Utente) that;
        return this.getUsername().equals(thatUtente.getUsername());
    }

    @Override
    public int hashCode(){
        return this.getUsername().hashCode();
    }

    @Override
    public String toString() {
        return "Utente{" +
                "username='" + username + '\'' +
                ", ruolo=" + ruolo +
                ", tessera='" + tessera + '\'' +
                ", attivo=" + attivo +
                '}';
    }
}
