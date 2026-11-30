package cz.gyarab.prg.e4.s2.hodina11;

import lombok.ToString;

import java.io.File;
import java.io.FileNotFoundException;
import java.security.KeyException;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

@ToString
public class UzivatelMultiton {
    String jmeno;
    int pocetKreditu;

    private UzivatelMultiton(String jmenoUzivatel) throws FileNotFoundException, KeyException {
        Scanner sc = new Scanner(new File("uzivatele.txt"));
        while(sc.hasNext()) {
            jmeno = sc.next();
            pocetKreditu = sc.nextInt();
            if (jmenoUzivatel.equals(jmeno)) {
                return;
            }
        }
        throw new KeyException(jmenoUzivatel);
    }

    private static Map<String, UzivatelMultiton> instances = new HashMap<>();

    public static UzivatelMultiton getInstance(String key) throws FileNotFoundException, KeyException {
        UzivatelMultiton instance = instances.get(key);
        if (instance == null) {
            instance = new UzivatelMultiton(key);
            instances.put(key, instance);
        }
        return instance;
    }
}
