package app;

import java.util.Scanner;

public class Driver {
	private static final String PATH = "database.txt";

	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		Session session = new Session();
		Database database = new Database(PATH);

		System.out.println("Welcome to TypingRace!\n");

		// The game is replayed until the user quits.
		while (true) {
			// Ask for difficulty and mode.
			System.out.println("Select Difficulty (1 = Easy, 2 = Medium, 3 = Hard)");
			int diffChoice = getChoice(input);
			System.out.println("Select Mode (1 = Normal, 2 = Practice, 3 = Timed)");
			int modeChoice = getChoice(input);

			String sentence = "";
			Difficulty diff = Difficulty.EASY;

			if (diffChoice == 1) {
				diff = Difficulty.EASY;
			} else if (diffChoice == 2) {
				diff = Difficulty.MEDIUM;
			} else {
				diff = Difficulty.HARD;
			}
			// Get the sentence from the database.
			sentence = database.getSentence(diff);

			if (sentence.isEmpty()) {
				System.out.println("Error: Could not load sentence. Check database.txt.");
				break;
			}
			// Print the sentence to console so the user is ready.
			System.out.println("\nYour sentence is:");
			System.out.println("--> " + sentence + " <--");

			// Gives heads-up about the time the user has if the chosen mode was timed.
			if (modeChoice == 3) {
				// To be fair, the time limit is dependent directly on the length of the
				// sentence.
				System.out.println("\nYou have " + sentence.length() * 200L + "ms to type the sentence.");
			}

			// Starts on enter
			System.out.print("\nPress Enter when ready.");
			input.nextLine();

			System.out.println("Go!");

			// Time is tracked from the moment the enter key is hit, to the moment the user
			// finishes
			// their sentence.
			long start = System.currentTimeMillis();
			String userAttempt = input.nextLine();
			long totalTime = System.currentTimeMillis() - start;

			// Check which type of Attempt was done, and instantiates that type using the
			// data.
			Attempt attempt;
			if (modeChoice == 2) {
				attempt = new PracticeAttempt(userAttempt, sentence, totalTime, diff);
			} else if (modeChoice == 3) {

				long timeLimitMs = sentence.length() * 200L;
				attempt = new TimedAttempt(userAttempt, sentence, totalTime, diff, timeLimitMs);
			} else {
				attempt = new Attempt(userAttempt, sentence, totalTime, diff);
			}

			// Attempt is added to the session, and results are displayed.
			session.addAttempt(attempt);
			System.out.println("\nAttempt Results:");
			System.out.println(attempt.toString());

			// Only continues if the user prints y.
			System.out.print("\nWould you like to play again? (y/n): ");
			String replay = input.nextLine().trim();
			if (!replay.equalsIgnoreCase("y")) {
				break;
			}
		}
		System.out.println(session.toString());
		System.out.println("\nPlay again soon!");

		input.close();
	}

	// Validates user input. User can only choose from 1 to 3.
	public static int getChoice(Scanner input) {
		// Loops until 1, 2, or 3.
		while (true) {
			System.out.print("Select 1, 2, or 3: ");
			String diff = input.nextLine().trim();
			if (diff.equals("1") || diff.equals("2") || diff.equals("3")) {
				return Integer.parseInt(diff);
			}
			System.out.println("Invalid choice. Please enter 1, 2, or 3.");
		}
	}

}
