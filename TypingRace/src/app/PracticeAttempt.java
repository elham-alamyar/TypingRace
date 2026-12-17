package app;

public class PracticeAttempt extends Attempt {
	
	public PracticeAttempt(String attempt, String reference, long elapsedMs, Difficulty difficulty) {
		super(attempt, reference, elapsedMs, difficulty);
	}

	// Practice attempts don't give score
	public double calculateScore() {
		return 0.0;
	}

	public String toString() {
		return "[Practice] " + super.toString();
	}
}

