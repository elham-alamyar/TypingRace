package tests;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Scanner;

import org.junit.jupiter.api.Test;

import app.Attempt;
import app.Database;
import app.Difficulty;
import app.Driver;
import app.PracticeAttempt;
import app.Session;
import app.TimedAttempt;

public class ReleaseTests {

	@Test
	public void testingTieBreakHigherAccuracyFirst() {
		Attempt sameWpmLowerAcc = new Attempt("abxxx", "abcde", 5000L, Difficulty.MEDIUM);
		Attempt sameWpmHigherAcc = new Attempt("abcdx", "abcde", 5000L, Difficulty.MEDIUM);

		int cmp = sameWpmHigherAcc.compareTo(sameWpmLowerAcc);
		// Should print a negative number because higher accuracy comes first on a WPM tie.
		System.out.println(cmp);
		assertTrue(cmp < 0, "Expected higher accuracy attempt to rank before lower accuracy attempt");
	}

	@Test
	public void testingExtraCharactersAccuracyPenalty() {
		Attempt extraChars = new Attempt("abcdef", "abc", 4000L, Difficulty.EASY);

		// 3 matching chars out of max length 6 -> should print 50.0.
		System.out.println(extraChars.getAccuracy());
		assertEquals(50.0, extraChars.getAccuracy(), 0.0001);
	}

	@Test
	public void testingEmptyAndZeroElapsedEdgeCases() {
		Attempt emptyAttempt = new Attempt("", "hello world", 5000L, Difficulty.EASY);
		Attempt negativeTime = new Attempt("hello", "hello", -200L, Difficulty.EASY);

		// Both should safely print 0.0 for WPM, and emptyAttempt should print 0.0 accuracy.
		System.out.println("Empty WPM: " + emptyAttempt.getWPM() + ", Acc: " + emptyAttempt.getAccuracy());
		System.out.println("Negative time WPM: " + negativeTime.getWPM());
		assertEquals(0.0, emptyAttempt.getWPM(), 0.0001);
		assertEquals(0.0, emptyAttempt.getAccuracy(), 0.0001);
		assertEquals(0.0, negativeTime.getWPM(), 0.0001);
	}

	@Test
	public void testingMissingDatabaseFile() {
		Database missingDb = new Database("missing_database_file.txt");
		String result = missingDb.getSentence(Difficulty.HARD);

		// Should print a FileNotFoundException message and then an empty string.
		System.out.println("Returned on missing file: [" + result + "]");
		assertEquals("", result);
	}

	@Test
	public void testingAllDifficultiesAndModes() {
		Session session = new Session();
		Attempt easy = new Attempt("fast fingers", "fast fingers", 3000L, Difficulty.EASY);
		Attempt medium = new PracticeAttempt("fast fingers", "fast fingers", 3200L, Difficulty.MEDIUM);
		Attempt hardOverTime = new TimedAttempt("fast fingers", "fast fingers", 8000L, Difficulty.HARD, 5000L);

		session.addAttempt(easy);
		session.addAttempt(medium);
		session.addAttempt(hardOverTime);

		String output = session.toString();
		// Should print all three attempts across EASY, MEDIUM, and HARD, including timed status.
		System.out.println(output);
		assertTrue(output.contains("[Practice]"));
		assertTrue(output.contains("[Timed]"));
	}
}