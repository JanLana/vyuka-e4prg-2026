package cz.gyarab.prg.e4.s1.hodina11;

import lombok.ToString;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

@ToString
public class UzivatelMultiton {
    String login;
    String password;
    int pocetKreditu;

    private UzivatelMultiton(String login, String password, int pocetKreditu) {
        this.login = login;
        this.password = password;
        this.pocetKreditu = pocetKreditu;
    }

    private static Map<String, UzivatelMultiton> vsechnyIntance;

    public static UzivatelMultiton getInstance(String uzivatelLogin) throws FileNotFoundException {
        if (vsechnyIntance == null) {
            vsechnyIntance = new HashMap<>();
        }

        UzivatelMultiton instance = vsechnyIntance.get(uzivatelLogin);
        if (instance == null) {
            instance = nactiUzivatele(uzivatelLogin);
            vsechnyIntance.put(uzivatelLogin, instance);
        }
        return instance;
    }

    private static UzivatelMultiton nactiUzivatele(String uzivatelLogin) throws FileNotFoundException {
        File soubor = new File("password.txt");
        UzivatelMultiton instance = null;

        Scanner sc = new Scanner(soubor);
        while(sc.hasNext()) {
            String l = sc.next();
            String p = sc.next();
            int pk = sc.nextInt();

            if (l.equals(uzivatelLogin)) {
                instance = new UzivatelMultiton(l, p, pk);
                break;
            }
        }
        return instance;
    }
}
