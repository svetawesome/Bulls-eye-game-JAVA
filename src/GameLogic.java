import java.util.Random;

public class GameLogic {
	private static final int NUM_LENGTH = 4;
	private static final int DIGITS_NUM = 10;
	private int[] secretNum = new int[NUM_LENGTH];
	private boolean[] isUsed = new boolean[DIGITS_NUM];
	private String history = "";
	private boolean win = false;

	public GameLogic() {
		restart();
	}

	public void restart() {
		for (int i = 0; i < DIGITS_NUM; i++) {
			isUsed[i] = false;
		}
		generateSecretNum();
		history = "";
		this.win = false;

	}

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
