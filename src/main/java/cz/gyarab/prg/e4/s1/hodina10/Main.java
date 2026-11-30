package cz.gyarab.prg.e4.s1.hodina10;

public class Main {
    static void main() {
        //ServerConfig.Builder builder;
        //builder = new ServerConfig.Builder("gyarab.ddns.net", 443);
        //builder.timeoutMs(500);
        //builder.useSsl(true);
        //ServerConfig c = builder.build();

        ServerConfig c2 = new ServerConfig.Builder("gyarab.ddns.net", 443)
                .useSsl(true)
                .build();

        System.out.println(c2);


        //ServerConfigV2 c3 = new ServerConfigV2.ServerConfigV2Builder()
        ServerConfigV2 c3 = ServerConfigV2.builder()
                .host("gyarab.ddns.net")
                .port(443)
                .useSsl(true)
                .build();

        System.out.println(c3);
    }
}



