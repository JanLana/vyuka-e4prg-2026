package cz.gyarab.prg.e4.s1.hodina11;

import java.io.FileNotFoundException;

public class Main {
    public static void upravKredity() throws FileNotFoundException {
        UzivatelMultiton u = UzivatelMultiton.getInstance("pepa");
        u.pocetKreditu += 100;
    }


    static void main() throws FileNotFoundException {
        UzivatelMultiton u = UzivatelMultiton.getInstance("jan");

        upravKredity();

        System.out.println(u);
    }
}
