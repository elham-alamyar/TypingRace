package app;

public interface Scorable {
	static final double MEDIUM_MULT = 1.5;
	static final double HARD_MULT = 3.0;
	
	double calculateScore();
	double getAccuracy();
	double getWPM();
}
