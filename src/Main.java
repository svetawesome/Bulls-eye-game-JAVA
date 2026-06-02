import javax.swing.JOptionPane;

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
			// System.out.println("My guess is: " + theGuess);
			// game.printSecretNumForTest();
			if (!checkNum(theGuess))
				JOptionPane.showMessageDialog(null, "Bad input, try again", "Error", JOptionPane.ERROR_MESSAGE);
			else {
				guessNum = convertToArray(theGuess);
				String result = game.checkGuess(guessNum);
				JOptionPane.showMessageDialog(null, result);
				// System.out.println("My guess is: " + guessNum[0] + guessNum[1] + guessNum[2]
				// + guessNum[3]);
			}
			// game.printSecretNumForTest();
		}
		// if (theGuess.length() != NUM_LENGTH) {
		// JOptionPane.showMessageDialog(null, "Bad input", "Error",
		// JOptionPane.ERROR_MESSAGE);
		// }

	}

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

	public static int[] convertToArray(String theGuess) {
		int[] guessNum = new int[NUM_LENGTH];
		for (int i = 0; i < NUM_LENGTH; i++) {
			char currentCh = theGuess.charAt(i);
			guessNum[i] = currentCh - '0';
		}
		return guessNum;
	}
}
