# Two-Player Wordle 

A two-player Wordle game for the terminal, written in Java. 

## Project Goal
My friends and I like playing Hangman and Wordle, but each has issues. Hangman sometimes feels like just guessing random letters with little strategy, and Wordle gives only one puzzle a day with no way to play a match against a friend. 
We want a word game that is player-based, uses Wordle color clues, and can be played more than once a day. 

## How It Works
One player (the word picker) types a secret 5 letter word. The screen clears so that the other player (the guesser) can not see it. The guesser gets 6 guesses to find the word. After each guess, every letter is shown in a colored box. 
If the colored box is green the letter is the right letter and it is in the right spot. If the colored box is yellow the letter is in the word but in a different spot. If the colored box is gray the letter is not in the word or every copy of that letter is already matched. 
Every word has to be 5 letters and in the word list. If it is not in the word list or five letters long the game shows an error message and asks again for input without using up a guess. 
When the round ends, the game shows who won and the secret word. It then updates the score. The guesser gets a point for correctly guessing the word, and the word picker gets a point if the guesser runs out of guesses. 
Afterwards the players can switch roles and play again as many times as they want. When they stop playing, the game shows the final score and who won the match. 

Diagram source file (edible in [draw.io](https://app.diagrams.net)): [docs/System_Diagram.drawio](docs/System_Diagram.drawio)
 
## MVP Scope 
- Let Player 1 enter a hidden 5-letter word
- Let Player 2 make six guesses
- Every guess and the hidden word has to be 5 letters and in the word list
- Green, yellow, and gray feedback after each guess
- Win and lose message with the actual word
- Let players switch roles and keep playing

## Future Plans
- Game modes like first to three wins
- Show which letters were already used
- Keep score across rounds

## Tech Stack 
- Java
- Jansi Library (for color and clearing the screen)
- Java Library
- GitHub 
- Git
- Terminal
- Word list file



