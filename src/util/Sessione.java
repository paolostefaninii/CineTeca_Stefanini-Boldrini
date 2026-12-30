package util;

import model.Utente;

public class Sessione {
    private static Sessione instance = new Sessione();
    private Utente utente;

    private Sessione(){

    }

    public static Sessione getInstance(){
        return instance;
    }

    public void login(Utente utente){
        this.utente = utente;
    }

    public void logout(){
        this.utente = null;
    }

    public Utente getUtente(){
        return this.utente;
    }
}
