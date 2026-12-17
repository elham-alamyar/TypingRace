package tests;

import org.junit.jupiter.api.Test;

import app.Attempt;
import app.Database;
import app.Difficulty;
import app.Driver;
import app.PracticeAttempt;
import app.Session;
import app.TimedAttempt;

public class PublicTests {

	@Test
	public void testingAttemptToString() {
		Attempt attempt1 = new Attempt("hello world", "hello world", 3000L, Difficulty.EASY);
		System.out.println(attempt1);
	}

	@Test
	public void testingGetAccuracy() {
		Attempt perfect = new Attempt("typing test", "typing test", 4000L, Difficulty.EASY);
		Attempt partial = new Attempt("typing txt", "typing test", 4000L, Difficulty.EASY);

		// Should print 100.0 and then a lower percentage.
		System.out.println(perfect.getAccuracy());
		System.out.println(partial.getAccuracy());
	}

	@Test
	public void testingGetWPM() {
		// 10 characters = 2 words in 0.5 minutes -> should print 40.0.
		Attempt attempt1 = new Attempt("0123456789", "0123456789", 30000L, Difficulty.EASY);
		System.out.println(attempt1.getWPM());

		// Zero elapsed time should safely return 0.0.
		Attempt zeroTime = new Attempt("hello", "hello", 0L, Difficulty.EASY);
		System.out.println(zeroTime.getWPM());
	}

	@Test
	public void testingCalculateScore() {
		Attempt easyAttempt = new Attempt("hello world", "hello world", 5000L, Difficulty.EASY);
		Attempt hardAttempt = new Attempt("hello world", "hello world", 5000L, Difficulty.HARD);

		// Hard difficulty should produce a higher score for the same speed and accuracy.
		System.out.println("Easy: " + easyAttempt.calculateScore());
		System.out.println("Hard: " + hardAttempt.calculateScore());
	}

	@Test
	public void testingCompareTo() {
		Attempt slower = new Attempt("abcde", "abcde", 10000L, Difficulty.EASY);
		Attempt faster = new Attempt("abcde", "abcde", 5000L, Difficulty.EASY);

		// Should print a positive number since faster comes before slower.
		System.out.println(faster.compareTo(slower));
	}

	@Test
	public void testingTotalAttemptsCounter() {
		Attempt.setTotalAttempts(0);
		new Attempt("one", "one", 1000L, Difficulty.EASY);
		new Attempt("two", "two", 1000L, Difficulty.MEDIUM);

		// Should print 2.
		System.out.println(Attempt.getTotalAttempts());
	}

	@Test
	public void testingDatabaseGetSentence() {
		Database db = new Database("database.txt");
		String sentence = db.getSentence(Difficulty.EASY);

		// Should print a sentence from the EASY section of database.txt.
		System.out.println(sentence);
	}

	@Test
	public void testingSubclassesAndSession() {
		Session session = new Session();
		Attempt normal = new Attempt("practice typing", "practice typing", 4000L, Difficulty.EASY);
		Attempt practice = new PracticeAttempt("practice typing", "practice typing", 4500L, Difficulty.EASY);
		Attempt timed = new TimedAttempt("practice typing", "practice typing", 3500L, Difficulty.MEDIUM, 10000L);

		session.addAttempt(normal);
		session.addAttempt(practice);
		session.addAttempt(timed);

		// Should print all attempts and session summary.
		System.out.println(session);
	}
}
