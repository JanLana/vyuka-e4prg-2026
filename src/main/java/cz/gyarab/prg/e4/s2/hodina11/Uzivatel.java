package cz.gyarab.prg.e4.s2.hodina11;

import java.io.File;
import java.io.FileNotFoundException;
import java.security.KeyException;
import java.util.Scanner;

public class Uzivatel {
    String jmeno;
    int pocetKreditu;

    /** nikdo to nevolejte!!! */
    public Uzivatel(String jmenoUzivatel) throws FileNotFoundException, KeyException {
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
}
