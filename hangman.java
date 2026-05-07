package Level2;

import java.util.Scanner;
import java.util.Random;

class Word {

    private String[] words = { "DADHI", "COMPUTER", "JAVA" };
    private String selectedWord;
    private char[] hiddenWord;

    // pick random word
    public void wordPicker() {
        Random random = new Random();
        selectedWord = words[random.nextInt(words.length)];

        hiddenWord = new char[selectedWord.length()];
        for (int i = 0; i < hiddenWord.length; i++) {
            hiddenWord[i] = '_';
        }
    }

    // print _ _ _ _
    public void printDash() {
        for (char c : hiddenWord) {
            System.out.print(c + " ");
        }
        System.out.println();
    }

    // replace _ with correct letter
    public boolean replaceDashWithChar(char inputChar) {
        boolean found = false;

        for (int i = 0; i < selectedWord.length(); i++) {
            if (selectedWord.charAt(i) == inputChar) {
                hiddenWord[i] = inputChar;
                found = true;
            }
        }
        return found;
    }

    // check if word is fully guessed
    public boolean isWordGuessed() {
        for (char c : hiddenWord) {
            if (c == '_') {
                return false;
            }
        }
        return true;
    }

    public String getSelectedWord() {
        return selectedWord;
    }
}

public class hangman {

    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);
        Word word = new Word();

        int attempts = 6;
        word.wordPicker();

        System.out.println("🎮 HANGMAN GAME STARTED");

        while (attempts > 0) {
            word.printDash();

            System.out.print("Enter a letter: ");
            char input = scan.next().toUpperCase().charAt(0);

            boolean correct = word.replaceDashWithChar(input);

            if (!correct) {
                attempts--;
                System.out.println("Wrong guess! Attempts left: " + attempts);
            }

            if (word.isWordGuessed()) {
                System.out.println("🎉 You won! Word: " + word.getSelectedWord());
                break;
            }
        }

        if (attempts == 0) {
            System.out.println("❌ Game Over! Word was: " + word.getSelectedWord());
        }

        scan.close();
    }
}
