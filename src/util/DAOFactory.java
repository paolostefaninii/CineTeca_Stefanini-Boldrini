package util;

import dao.*;

public class DAOFactory {
    private static DAOFactory instance = new DAOFactory();
    private FilmDAO filmDAO;
    private PrestitoDAO prestitoDAO;
    private CopiaDAO copiaDAO;
    private UtenteDAO utenteDAO;
    private SocioDAO socioDAO;
    private RegistaDAO registaDAO;

    private DAOFactory(){
        this.filmDAO = new FilmDAOFile();
        this.prestitoDAO = new PrestitoDAOFile();
        this.copiaDAO = new CopiaDAOFile();
        this.utenteDAO = new UtenteDAOFile();
        this.socioDAO = new SocioDAOFile();
        this.registaDAO = new RegistaDAOFile();
    }

    public static DAOFactory getInstance(){
        return instance;
    }

    public FilmDAO getFilmDAO() {
        return this.filmDAO;
    }

    public PrestitoDAO getPrestitoDAO() {
        return this.prestitoDAO;
    }

    public CopiaDAO getCopiaDAO() {
        return this.copiaDAO;
    }

    public UtenteDAO getUtenteDAO() {
        return this.utenteDAO;
    }

    public SocioDAO getSocioDAO() {
        return this.socioDAO;
    }

    public RegistaDAO getRegistaDAO() {
        return this.registaDAO;
    }
}
