package cz.gyarab.prg.e4.s2.hodina11;

import java.io.FileNotFoundException;
import java.security.KeyException;

public class Main {
    static void pridejKredit() throws FileNotFoundException, KeyException {
        UzivatelMultiton u = UzivatelMultiton.getInstance("pepa");
        u.pocetKreditu += 100;
    }


    static void main() throws FileNotFoundException, KeyException {
        UzivatelMultiton u = UzivatelMultiton.getInstance("pepa");

        pridejKredit();

        System.out.println(u);
    }
}
