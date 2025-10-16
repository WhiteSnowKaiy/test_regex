import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) throws IOException {
        // Bod za pozornost pls

        // Info:
        // Máš tu rádoby debug, tedy první to vypíše vše co je v arraylistu hrac
        // Pak ti to vypíše debug chyby C1-6 pokud se něco nevalidovalo (aby si věděla kde to failnulo)
        // Až pak máš výpis dle zadání

        ArrayList<Hrac> hrac = new ArrayList<>();

        FileReader fr = new FileReader("src/vstupJenPlatne.txt");
        BufferedReader br = new BufferedReader(fr);
        String line;


        while ((line = br.readLine()) != null){
            String nick = "";
            String date = "";
            String phone = "";
            String favourite_game = "";
            int hours_played = -1;
            String[] data = line.split(";");
            try {
                nick = data[0];
                date = data[1];
                phone = data[2];
                favourite_game = data[3];
                hours_played = Integer.parseInt(data[4]);
            } catch (Exception e) {
                System.out.println("--- NASTALA CHYBA V UKLADANI DO PROMENNYCH ---");
                e.printStackTrace();
            }
            try {
                Hrac h = new Hrac(nick, date, phone, favourite_game, hours_played);
                hrac.add(h);
            } catch (Exception e) {
                System.out.println("--- NASTALA CHYBA V UKLADANI DO HRAC ---");
                e.printStackTrace();
            }
        }
        br.close();
        fr.close();
        hrac.forEach(System.out::println);
        hrac.forEach(Hrac::selfValidate);
        for (Hrac h : hrac) {
            if (h.is_player_valid){
                System.out.println("Přihláška hráče " + h.nick + " je validní");
            } else {
                System.out.println("Přihláška hráče není validní");
            }
        }
    }
}