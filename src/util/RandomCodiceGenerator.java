package util;

import java.util.HashMap;
import java.util.UUID;

public class RandomCodiceGenerator {

    private static final HashMap<String,Integer> codici = new HashMap<>();

    private RandomCodiceGenerator(){};

    public static String creaCodice(String prefisso){
        return prefisso+"-"+ UUID.randomUUID().toString().substring(0,8);
    }
}
