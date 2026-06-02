import javax.swing.JOptionPane;

/*
 * This class is the user interface to the player of the game "bull eye", it uses chat boxes to interact with the user.
 */
public class Main {

	private static final int NUM_LENGTH = 4;
	private static final int DIGITS_NUM = 10;

	public static void main(String[] args) {

		int[] guessNum = new int[NUM_LENGTH];
		JOptionPane.showMessageDialog(null, "Welcome to the Game bullseye!");
		GameLogic game = new GameLogic();
		String theGuess;

		while (!game.getWin()) {
			theGuess = JOptionPane.showInputDialog(null, game.getHistory() + "please enter your guess:");
			if (theGuess == null) {
				JOptionPane.showMessageDialog(null, "Thanks for playing, goodbye!");
				break;
			}
			if (!checkNum(theGuess))
				JOptionPane.showMessageDialog(null, "Bad input, try again", "Error", JOptionPane.ERROR_MESSAGE);
			else {
				guessNum = convertToArray(theGuess);
				String result = game.checkGuess(guessNum);
				JOptionPane.showMessageDialog(null, result);
			}
			if (game.getWin()) {
				int answer = JOptionPane.showConfirmDialog(null, "You Won!" + "\n It took you " + game.getNumOfGuesses()
						+ " guesses.\n Do you want to play again?", "Victory!", JOptionPane.YES_NO_OPTION);
				if (answer == JOptionPane.YES_OPTION) {
					game.restart();
				} else {
					JOptionPane.showMessageDialog(null, "Thanks for playing, goodbye!");
				}
			}
		}

	}

	// this method gets a string with a guess of the number.
	// it check that the string consists of 4 characters that are digits.
	// the method returns a boolean of true if the string is OK or false.
	public static boolean checkNum(String theGuess) {
		if (theGuess.length() != NUM_LENGTH)
			return false;
		boolean[] isUsed = new boolean[DIGITS_NUM];
		for (int i = 0; i < NUM_LENGTH; i++) {
			char currentCh = theGuess.charAt(i);
			if (!Character.isDigit(currentCh))
				return false;
			if (isUsed[currentCh - '0'])
				return false;
			else
				isUsed[currentCh - '0'] = true;
		}
		return true;

	}

	// this method gets a string of the guess(after input validation) and converts
	// it to an array of numbers.
	// it return the array.
	public static int[] convertToArray(String theGuess) {
		int[] guessNum = new int[NUM_LENGTH];
		for (int i = 0; i < NUM_LENGTH; i++) {
			char currentCh = theGuess.charAt(i);
			guessNum[i] = currentCh - '0';
		}
		return guessNum;
	}
}
