import org.fusesource.jansi.Ansi;
import org.fusesource.jansi.AnsiConsole;

// Two Player Wordle where Player 1 picks a secret word and Player 2 tries to guess it.

public class WordleGame {
	public static void main(String[] args) {
		// Using this line so the colors show on Windows, and not just Linux
		AnsiConsole.systemInstall();
		String secretWord = fiveLetterWord("Player 1 enter your 5 letter word: ");
		
		// Clears the screen so that player 2 can not see the word.
                Ansi clearScreen = Ansi.ansi();
                clearScreen.eraseScreen();
                IO.print(clearScreen);
		IO.println("Player 1 has picked the word.");

		int guess = 1;
		while (guess <= 6) {
			String guessWord = fiveLetterWord("Player 2 enter guess " + guess + ": ");
			guess++;
			IO.println("You guessed: " + guessWord);
		}
		AnsiConsole.systemUninstall();
	}

        // Method that lets both player 1 and player 2 have to enter a valid 5 letter word without repeated code
	public static String fiveLetterWord(String prompt) {
		String word = "";
		boolean valid = false;

		while (!valid) {
			word = IO.readln(prompt);

			// null is if there are no more lines to read such as reading a file with no more lines.
			if (word == null) {
				IO.println();
				IO.println("Closing game because there is no input.");
				AnsiConsole.systemUninstall();
				System.exit(0);
			}
			word = word.trim().toLowerCase();

			valid = word.length() == 5;

			// checks that every letter is valid (not a number) 
			for (int i = 0; i < word.length(); i++) {
				char letter = word.charAt(i);
				if (letter < 'a' || letter > 'z')
					valid = false;
			}

			if (!valid) 
				IO.println("Not a 5 letter word. Try again.");
		}		
		return word;
	}
}
		

