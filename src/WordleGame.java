import org.fusesource.jansi.Ansi;
import org.fusesource.jansi.AnsiConsole;

// Two Player Wordle where Player 1 picks a secret word and Player 2 tries to guess it.

public class WordleGame {
	public static void main(String[] args) {
		// Using this line so the colors show on Windows, and not just Linux
		AnsiConsole.systemInstall();

		String secretWord = "";
		boolean valid = false;

		while (!valid) {
			secretWord = IO.readln("Player 1 enter your 5 letter word: ");

			// null is if there are no more lines to read such as reading a file with no more lines.
			if (secretWord == null) {
				IO.println();
				IO.println("Closing game because there is no input.");
				AnsiConsole.systemUninstall();
				return;
			}
			secretWord = secretWord.trim().toLowerCase();

			valid = secretWord.length() == 5;

			// checks that every letter is valid (not a number) 
			for (int i = 0; i < secretWord.length(); i++) {
				char letter = secretWord.charAt(i);
				if (letter < 'a' || letter > 'z')
					valid = false;
			}

			if (!valid) 
				IO.println("Not a 5 letter word. Try again.");
		}
		// Clears the screen so that player 2 can not see the word.
		Ansi clearScreen = Ansi.ansi();
		clearScreen.eraseScreen();
		IO.print(clearScreen);
		
		IO.println("Player 1 has picked the word.");
		AnsiConsole.systemUninstall();
	}


}
		

