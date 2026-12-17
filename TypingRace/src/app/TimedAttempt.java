package app;

public class TimedAttempt extends Attempt {
	private long timeLimitMs;
	
	public TimedAttempt(String attempt, String reference, long elapsedMs, Difficulty difficulty, long timeLimitMs) {
		super(attempt, reference, elapsedMs, difficulty);
		this.timeLimitMs = timeLimitMs;
	}

	public long getTimeLimitMs() {
		return timeLimitMs;
	}

	public void setTimeLimitMs(long timeLimitMs) {
		this.timeLimitMs = timeLimitMs;
	}
	
	public boolean isFailed() {
		return getElapsedMs() > timeLimitMs;
	}

	// The faster you finish, the more points that are earned.
	public double calculateScore() {
		long elapsed = getElapsedMs();
		if (isFailed() || elapsed <= 0) {
			return 0.0;
		}
		return super.calculateScore() * ((double) timeLimitMs / elapsed);
	}
	
	public String toString() {
		return "[Timed] " + super.toString() +
				(String.format(" (%s!)", isFailed()? "Failed" : "Passed"));
	}
}
