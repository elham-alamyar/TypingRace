package app;

public class Attempt implements Comparable<Attempt>, Scorable {
	private static int totalAttempts = 0;

	private String attempt;
	private String reference;
	private long elapsedMs;
	private Difficulty difficulty;

	public Attempt(String attempt, String reference, long elapsedMs, Difficulty difficulty) {
		this.attempt = attempt;
		this.reference = reference;
		this.elapsedMs = elapsedMs;
		this.difficulty = difficulty;
		totalAttempts++;
	}

	public Attempt() {
		this("", "", 0, Difficulty.EASY);
	}

	public String getAttempt() {
		return attempt;
	}

	public void setAttempt(String attempt) {
		this.attempt = attempt;
	}

	public String getReference() {
		return reference;
	}

	public void setReference(String reference) {
		this.reference = reference;
	}

	public long getElapsedMs() {
		return elapsedMs;
	}

	public void setElapsedMs(long elapsedMs) {
		this.elapsedMs = elapsedMs;
	}

	public Difficulty getDifficulty() {
		return difficulty;
	}

	public void setDifficulty(Difficulty difficulty) {
		this.difficulty = difficulty;
	}

	public static int getTotalAttempts() {
		return totalAttempts;
	}

	public static void setTotalAttempts(int totalAttempts) {
		Attempt.totalAttempts = totalAttempts;
	}

	public double getAccuracy() {
		if (this.reference == null || this.reference.isEmpty() || this.attempt == null) {
			return 0.0;
		}

		double acc = 0.0;
		
		// Prevents out of bounds.
		int minLength = Math.min(attempt.length(), reference.length());
		for (int i = 0; i < minLength; i++) {
			// Compares each letter.
			if (this.attempt.charAt(i) == this.reference.charAt(i)) {
				acc++;
			}
		}
		// So missed letters/extra letters are also counted as misses.
		int maxLength = Math.max(attempt.length(), reference.length());
		return 100.0 * (double) acc / maxLength;
	}

	public double getWPM() {
		if (this.attempt == null || this.attempt.isEmpty() || this.elapsedMs <= 0) {
	        return 0.0;
	    }
		
		// Dividing by 5 gives a good approximation of keystrokes per minute.
		// This is a standard amongst most typing games.
	    double words = this.attempt.length() / 5.0;
	    double minutes = this.elapsedMs / 60000.0;
	    return (double) words / minutes;
	}

	// The score for this attempt only.
	public double calculateScore() {
		double mult = 1.0;
		
		if (difficulty == Difficulty.MEDIUM) {
			mult = Scorable.MEDIUM_MULT;
		}
		else if (difficulty == Difficulty.HARD) {
			mult = Scorable.HARD_MULT;
		}
		
		return getWPM() * (getAccuracy() / 100) * mult;
	}

	public String toString() {
		return String.format("Score: %.2f, Accuracy: %.2f, WPM: %.2f, Time Taken (ms): %d", 
				calculateScore(), getAccuracy(), getWPM(), getElapsedMs());
	}

	// Compares WPM first then the accuracy.
	public int compareTo(Attempt other) {
		if (Double.compare(getWPM(), other.getWPM()) == 0) {
			if (Double.compare(getAccuracy(), other.getAccuracy()) == 0) {
				return 0;
			}
			return Double.compare(getAccuracy(), other.getAccuracy());
		}
		return Double.compare(other.getWPM(), getWPM());
	}

}
