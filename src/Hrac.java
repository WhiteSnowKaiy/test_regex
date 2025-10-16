import java.util.Objects;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Hrac {
    String nick;
    String date;
    String phone;
    String favourite_game;
    int hours_played;
    boolean is_player_valid;

    Pattern nickP = Pattern.compile("^xXx_.*xXx$");

    boolean selfValidate(){
        /*Returns true if hrac is valid, false if invalid*/
        if (Objects.equals(nick, "") || Objects.equals(date, "") || Objects.equals(phone, "") || Objects.equals(favourite_game, "") || hours_played == -1){
            System.out.println("C1");
            is_player_valid = false;
            return false;
        }

        if (!nickP.matcher(nick).matches()) {
            System.out.println("C2");
            is_player_valid = false;
            return false;
        }
        if (!(nick.length() >= 15)){
            System.out.println("C3");
            is_player_valid = false;
            return false;
        }
        if (!(nick.length() <= 20)){
            System.out.println("C4");
            is_player_valid = false;
            return false;
        }

        // Date nevaliduju protože nemám tucha jak
        // Phone taky
        if (favourite_game.compareTo("CS:GO") < 0 || favourite_game.compareTo("Valorant") < 0 || favourite_game.compareTo("League of Legends") < 0 || favourite_game.compareTo("Fortnite") < 0) {
            // Nevím proč to nevaliduje CSGO a Lolko správně, ikdyž jsou doslova stejný.
            System.out.println("C5");
            is_player_valid = false;
            return false;
        }
        if (!(hours_played <= 9999)) {
            System.out.println("C6");
            is_player_valid = false;
            return false;
        }

        is_player_valid = true;
        return true;
    }

    @Override
    public String toString() {
        return "Hrac{" +
                "nick='" + nick + '\'' +
                ", date='" + date + '\'' +
                ", phone='" + phone + '\'' +
                ", favourite_game='" + favourite_game + '\'' +
                ", hours_played=" + hours_played +
                '}';
    }

    public Hrac(String nick, String date, String phone, String favourite_game, int hours_played) {
        this.nick = nick;
        this.date = date;
        this.phone = phone;
        this.favourite_game = favourite_game;
        this.hours_played = hours_played;
    }
}
