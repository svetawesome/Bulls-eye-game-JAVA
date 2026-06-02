import java.util.Random;

/* 
 * This class is the Game Logic for the game "bulls eye", with it you can create a new game that generates a number to guess. 
 * It keeps a history of the player guesses.
 */
public class GameLogic {
	private static final int NUM_LENGTH = 4;
	private static final int DIGITS_NUM = 10;
	private int[] secretNum = new int[NUM_LENGTH];
	private boolean[] isUsed = new boolean[DIGITS_NUM];
	private String history = "";
	private boolean win = false;

	// The constructor uses the restart method, we don't want to create a new game
	// each time out of consideration to memory

	public GameLogic() {
		restart();
	}

	// this method initialises the game.
	// It initialises the history of guesses the Win state to false and generates a
	// new number.
	public void restart() {
		for (int i = 0; i < DIGITS_NUM; i++) {
			isUsed[i] = false;
		}
		generateSecretNum();
		history = "";
		this.win = false;

	}

//this method generates a new number for the game
	private void generateSecretNum() {
		Random rand = new Random();
		int i = 0;
		while (i < NUM_LENGTH) {
			int tempRandom = rand.nextInt(10);
			if (isUsed[tempRandom] == false) {
				secretNum[i] = tempRandom;
				isUsed[tempRandom] = true;
				i++;
			}
		}
	}

	/*
	 * this method gets an array with the guess from the player(already checked for
	 * errors), and checks if the number the player guessed is similar to the number
	 * the game generated. for each number that is in the generated number but not
	 * in the right place the hits get a plus one. For each number that is also in
	 * the right place the bulls gets a plus one. the method keeps a string with the
	 * guess, number of hits and number of bulls in the history, and returns this
	 * string.
	 * 
	 */
	public String checkGuess(int[] guessNum) {
		int bulls = 0;
		int hits = 0;
		String guessStr = "";

		for (int i = 0; i < NUM_LENGTH; i++) {
			int digit = guessNum[i];
			guessStr = guessStr + digit;
			if (isUsed[digit]) {
				if (digit == secretNum[i]) {
					bulls++;
				} else
					hits++;
			}
		}
		if (bulls == NUM_LENGTH)
			win = true;
		guessStr = guessStr + "-> " + bulls + " bulls, " + hits + " hits";
		history = history + guessStr + "\n";
		return (guessStr);

	}

	public boolean getWin() {
		return this.win;
	}

	public String getHistory() {
		return history;

	}

	public void printSecretNumForTest() {
		System.out.print("The secret number is: ");
		for (int i = 0; i < NUM_LENGTH; i++) {
			System.out.print(secretNum[i]);
		}
		System.out.println(); // ירידת שורה בסוף ההדפסה
	}
}
