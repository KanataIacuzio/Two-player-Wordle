import org.fusesource.jansi.Ansi;
import org.fusesource.jansi.AnsiConsole;

// Two Player Wordle where Player 1 picks a secret word and Player 2 tries to guess it.

public class WordleGame {
	public static void main(String[] args) {
		// Using this line so the colors show on Windows, and not just Linux.
		AnsiConsole.systemInstall();
		String secretWord = fiveLetterWord("Player 1 enter your 5 letter word: ");
		
		// Clears the screen so that player 2 can not see the word.
                Ansi clearScreen = Ansi.ansi();
                clearScreen.eraseScreen();
                IO.print(clearScreen);
		IO.println("Player 1 has picked the word.");

		int guess = 1;
		boolean won = false;

		while (guess <= 6 && !won) {
			String guessWord = fiveLetterWord("Player 2 enter guess " + guess + ": ");
			guess++;

			// colors[] holds the color for each letter of the guess (- = gray, y = yellow, g = green).
			char[] colors = new char[5];
			// taken[] tracks the letters so each letter in the secret word will only be matched once.
			boolean[] taken = new boolean[5];

			// loop to find the letters that are in the right spot (will be green).
			// letters that are not green get a - for now until the next loop checks if it should be yellow.
			for (int i = 0; i < 5; i++) {
				if (guessWord.charAt(i) == secretWord.charAt(i)) {
					colors[i] = 'g';
					taken[i] = true;
				}
				else 
					colors[i] = '-';
			}

			// loop finds the letters that are in the word but not in the right spot (will be yellow)
			// have to do green first so a yellow does not take the spot of a green 
			for (int i = 0; i < 5; i++) {
				for (int j = 0; j < 5; j++) {
					if (colors[i] == '-' && !taken[j] && guessWord.charAt(i) == secretWord.charAt(j)) {
						colors[i] = 'y';
						taken[j] = true;
					}
				}
			}

			// prints each letter in the colored box that represents the position
			String upperCase = guessWord.toUpperCase();
			for (int i = 0; i < 5; i++) {
				Ansi coloredBox = Ansi.ansi();
				if (colors[i] == 'g') {
					coloredBox.bg(Ansi.Color.GREEN);
					coloredBox.fg(Ansi.Color.BLACK);
				}
				else if (colors[i] == 'y') {
					coloredBox.bg(Ansi.Color.YELLOW);
					coloredBox.fg(Ansi.Color.BLACK);
				}
				else {
					// Jansi does not have a standard gray color so I will choose a bright black to mimic it
					coloredBox.bgBright(Ansi.Color.BLACK);
					coloredBox.fg(Ansi.Color.BLACK);
				}
				coloredBox.a(" " + upperCase.charAt(i) + " ");
				coloredBox.reset();
				IO.print(coloredBox);
			}
			IO.println();

			// Win conditions and win messages
			if (guessWord.equals(secretWord)) 
				won = true;

			if (won)
				IO.println("Player 2 wins! The word was " + secretWord.toUpperCase() + ".");
			else 
				IO.println("You lose (out of guesses). The word was " + secretWord.toUpperCase() + ".");
		}
		AnsiConsole.systemUninstall();
	}

        // Method that lets both player 1 and player 2 have to enter a valid 5 letter word without repeated code.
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

			// checks that every letter is valid (not a number).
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
		

