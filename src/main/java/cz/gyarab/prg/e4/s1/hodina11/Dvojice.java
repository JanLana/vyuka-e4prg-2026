package cz.gyarab.prg.e4.s1.hodina11;

public class Dvojice<A,B> {
    private A prvni;
    private B druhy;

    public Dvojice(A prvni, B druhy) {
        this.prvni = prvni;
        this.druhy = druhy;
    }

    @Override
    public String toString() {
        return "Dvojice{" +
                "prvni=" + prvni +
                ", druhy=" + druhy +
                '}';
    }

    public A getPrvni() {
        return prvni;
    }

    public void setPrvni(A prvni) {
        this.prvni = prvni;
    }

    public B getDruhy() {
        return druhy;
    }

    public void setDruhy(B druhy) {
        this.druhy = druhy;
    }

    static void main() {
        Dvojice<String, Integer> dvojiceRetezecACislo = new Dvojice<String, Integer>("ahoj", 123);

        dvojiceRetezecACislo.setPrvni("pepa");
        dvojiceRetezecACislo.setDruhy("josef");

        Dvojice<String, String> dvojice = new Dvojice<>("a", "b");

        dvojice.setPrvni("pepa");
        dvojice.setDruhy("josef");


        System.out.println(dvojiceRetezecACislo);
    }
}
