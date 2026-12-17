package app;

import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;

public class Database {
	private String path;
	
	public Database(String path) {
		this.path = path;
	}

	
	public String getPath() {
		return path;
	}


	public void setPath(String path) {
		this.path = path;
	}


	public String getSentence(Difficulty diffculty) {
		String result = "";
		int sentenceNum = (int) (Math.random() * 20);
		int i = 0;
		
		try (Scanner reader = new Scanner(new File(path))) {
			boolean sectionFound = false;
		
			while (reader.hasNextLine()) {
				String line = reader.nextLine().trim();
				
				// Find the section first.
				if (!sectionFound) {
					if (line.equals(diffculty.name())) {
						sectionFound = true;
						// Since there's always an empty line after difficulty.
						reader.nextLine();
					}
					continue;
				}
				
				// Empty lines are the separators of sentences.
				if (line.isEmpty()) {
					// Unless it indicates the end of our desired sentence.
					if (i == sentenceNum) {
						return result;
					}
					i++;
					continue;
				}
				if (i == sentenceNum) {
					// Some part of the sentence already exists.
					if (!result.isEmpty())  {
						result += " ";
					}
					result += (line);
				}
			}
			
			return result;
			
		}
		catch (FileNotFoundException e) {
			System.out.print("\n" + e.getMessage());
		}
		return "";
	}
}
