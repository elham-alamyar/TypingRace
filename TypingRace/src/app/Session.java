package app;

import java.util.ArrayList;
import java.util.Collections;

public class Session implements Scorable {
	private ArrayList<Attempt > attempts;

	public ArrayList<Attempt> getAttempts() {
		return new ArrayList<Attempt>(this.attempts);
	}

	public void setAttempts(ArrayList<Attempt> attempts) {
		this.attempts = new ArrayList<Attempt>(this.attempts);
	}

	// Average score amongst all attempts.
	public double calculateScore() {
		if (attempts.isEmpty()) {
			return 0.0;
		}
		
		double score = 0.0;
		for (Attempt att : attempts) {
			score += att.calculateScore();
		}
		return (double) score / attempts.size();
	}

	// Average accuracy.
	public double getAccuracy() {
		if (attempts.isEmpty()) {
			return 0.0;
		}
		
		double acc = 0.0;
		for (Attempt att : attempts) {
			acc += att.getAccuracy();
		}
		
		return (double) acc / attempts.size();
	}

	// Average WPM.
	public double getWPM() {
		if (attempts.isEmpty()) {
			return 0.0;
		}
		
		double wpm = 0.0;
		for (Attempt att : attempts) {
			wpm += att.getWPM();
		}
		
		return (double) wpm / attempts.size();
	}
	
	public String toString() {
		StringBuilder result = new StringBuilder("\n");
		ArrayList<Attempt> sorted = getAttempts();
		Collections.sort(sorted);
		result.append(
				"Played a total of " + Attempt.getTotalAttempts() + " games:");
		
		for (Attempt att : sorted) {
			// So it isn't zero-indexed.
			int gameNum = attempts.indexOf(att) + 1;
			result.append(gameNum).append(". ");
			result.append(att.toString());
			result.append("\n");
		}
		
		result.append("\n");
		result.append("Average of all games:\n");
		result.append(String.format("Score: %d, Accuracy: %.2f, WPM: %.2f", 
				calculateScore(), getAccuracy(), getWPM()));
		
		return result.toString();
	}
	
}
