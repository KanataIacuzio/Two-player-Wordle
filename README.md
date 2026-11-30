# Two-Player Wordle 

A two-player Wordle game for the terminal, written in Java. 

## The Problem
My friends and I like playing Hangman and Wordle, but each has issues. Hangman sometimes feels like just guessing random letters with little strategy, and Wordle gives only one puzzle a day with no way to play a match against a friend. 
We want a word game that is player-based, uses Wordle color clues, and can be played more than once a day. 

## How It Works
One player (the word picker) types a secret 5 letter word. The screen clears so that the other player (the guesser) can not see it. The guesser gets 6 guesses to find the word. After each guess, every letter is shown in a colored box. 
If the colored box is green the letter is the right letter and it is in the right spot. If the colored box is yellow the letter is in the word but in a different spot. If the colored box is gray the letter is not in the word or every copy of that letter is already matched. 
Every word has to be 5 letters and in the word list. If it is not in the word list or five letters long the game shows an error message and asks again for input without using up a guess. 
When the round ends, the game shows who won and the secret word. It then updates the score. The guesser gets a point for correctly guessing the word, and the word picker gets a point if the guesser runs out of guesses. 
Afterwards the players can switch roles and play again as many times as they want. When they stop playing, the game shows the final score and who won the match. 


![](System_Diagram.png)

Diagram source file (editable in [draw.io](https://app.diagrams.net)): [docs/System_Diagram.drawio](docs/System_Diagram.drawio)

## Tech Stack
- Language: Java 25 (the code uses "IO.println" and "IO.readln" which will need Java 25 and newer)
- Library: Jansi 2.4.1 for colored letter boxes and clearing the screen (Jansi Library is already in the library folder).
- Tools: Git, GitHub, terminal
- Data Storage: words.txt is a text file with one 5 letter word per line (from [dracos/valid-wordle-words.txt](https://gist.github.com/dracos/dd0668f281e685bad51479e5acaadb93))

## Setup
- Need Java 25 or newer (check with: java -version)
- Need Git (to clone)
- A bash terminal (Linux, macOS, or WSL on Windows)

## Steps 
- Clone the repo and go into the folder: 
  - git clone https://github.com/KanataIacuzio/Two-player-Wordle.git
  - cd Two-player-Wordle
- Compile the code: 
  - javac -cp library/jansi-2.4.1.jar -d bin src/*.java
- Run the game in a bash terminal (has to be run from the Two-player-Wordle folder so that it can find words.txt)
  - For bash
    - java --enable-native-access=ALL-UNNAMED -cp "bin:library/jansi-2.4.1.jar" WordleGame

### Example 
- Player 1 picks the word 
  - Screen clears after so that Player 2 can not see it.
- Player 1 enter your 5 letter word: maple
- Player 1 has picked the word.
- Player 2 enter guess 1: bda
- Not a 5 letter word. Try again.
- Player 2 enter guess 1: ldadf 
- That is not in the word list. Try again. 
- Player 2 enter guess 1: cable
- C A B L E (gray, green, gray, green, green)
- Player 2 enter guess 2: maple
- M A P L E (all green) 
- Player 2 wins! The word was MAPLE.
- Score: Player 1: 0 | Player 2: 1
- Play again and switch roles? (y/n): n
- Final score: Player 1: 0 | Player 2: 1
- Player 2 wins the match!
- Thanks for playing!

- In the actual game each letter is inside a colored box.

## Roadmap

### MVP

- [x] Set up Git repo and environment
- [x] Get Jansi to print a colored letter
- [x] Let Player 1 enter a hidden 5 letter word
- [x] Let Player 2 make six guesses
- [x] Write the green, yellow, and gray feedback (handle repeating letters)
- [x] Show the color feedback with Jansi
- [x] Add the win and lose messages
- [x] Check guesses and hidden word against the word list
- [x] Let players switch roles and keep playing

### Schedule Features
- [x] Keep score across multiple rounds (built on the scoreTracking branch then merged to main)
- [ ] Show which letters were already used
- [ ] Game modes like first to three wins

## Demo 
[Video walkthrough](https://drive.google.com/file/d/1iYgLgmdG8Z6aRG0ZLDI60Rt8xnvgaCG0/view?usp=sharing)


