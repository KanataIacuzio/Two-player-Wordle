import org.fusesource.jansi.Ansi;
import org.fusesource.jansi.AnsiConsole;

// Two Player Wordle where Player 1 picks a secret word and Player 2 tries to guess it.

public class WordleGame {
	public static void main(String[] args) {
		// Using this line so the colors show on Windows, and not just Linux
		AnsiConsole.systemInstall();
		// printing a green letter to test that it works
		Ansi greenLetter = Ansi.ansi();
		greenLetter.bg(Ansi.Color.GREEN);
		greenLetter.fg(Ansi.Color.BLACK);
		greenLetter.a(" A ");
		greenLetter.reset();
		System.out.println(greenLetter);

		AnsiConsole.systemUninstall();
	}
}
