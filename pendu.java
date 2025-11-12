import java.util.Random;
import java.util.Scanner;

public class pendu {
    public static String[] listWord = { "bonjour", "note", "feutre", "ordinateur", "souris" };
    public static Scanner scan = new Scanner(System.in);
    public static boolean findLetter = false;
    // public static boolean win = false;
    public static int numberFindLetter = 0;
    public static int errorCount = 0;
    public static String[] wordChoose;
    public static String[] hiddenWord = { "_", "_", "_", "_", "_", "_", "_", "_", "_", "_", "_", "_", "_", "_", "_",
            "_", "_", "_", "_", "_", "_", "_", "_", "_", "_", "_", "_" };

    public static void main(String[] args) {
        randomWord();
        while (errorCount < 8) {
            game();
            if (errorCount == 7 || numberFindLetter == wordChoose.length) {
                display();
                replayGame();
            }
        }
    }

    public static void reset() {

        findLetter = false;
        errorCount = 0;
        for (int i = 0; i < hiddenWord.length; i++) {

            hiddenWord[i] = "_";
        }
    }

    public static void randomWord() {

        int index = new Random().nextInt(listWord.length);
        String randomWord = listWord[index];
        wordChoose = randomWord.split("");
        System.out.println(randomWord);
    }

    public static void display() {

        for (int i = 0; i < wordChoose.length; i++) {
            System.out.println(hiddenWord[i]);
        }

    }

    public static void play() {
        System.out.println("Veuillez donner une lettre : ");
        String letterPlayer = scan.next();
        if (letterPlayer.length() != 1) {
            System.out.println("Erreur de saisie. Recommencez.");
            play();
            return;
        }
        String letter = letterPlayer.toLowerCase();
        findLetter = false;
        for (int i = 0; i < wordChoose.length; i++) {
            if (letter.equals(wordChoose[i])) {
                hiddenWord[i] = letter;
                findLetter = true;
                numberFindLetter++;
                System.out.println("Il vous reste " + (6 - errorCount) + " chances");
            }
        }
        if (findLetter == false) {

            System.out.println("La lettre " + letter + " n'est pas dans le mot");
            System.out.println("Il vous reste " + (6 - errorCount) + " chances");
            errorCount++;
        }
    }

    public static void game() {
        System.out.println("===================");
        display();
        play();
    }

    public static void replayGame() {
        System.out.println("La partie est terminée. Voulez vous recommencer ? (O):Oui (N):Non");
        String replayGame = scan.next();
        if (replayGame.length() != 1) {
            System.out.println("Veuillez entrer le bon caractère");
            replayGame();
            return;
        }
        replayGame.toUpperCase();
        if (replayGame.equals("O")) {
            reset();
            game();
        } else {
            System.exit(0);
        }

    }
}
// changer l'index dans choiceWord