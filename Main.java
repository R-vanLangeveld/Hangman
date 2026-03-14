import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {

  public static void main(String[] args) {
    // Asks the user if they want to play and gets user input
    Scanner startInput = new Scanner(System.in);
    System.out.println("Type Y or YES to play a Game of Hangman: ");
    String input = "";

    if (startInput.hasNextLine()) {
      input = startInput.nextLine();
    } else {
      startInput.close();
    }
    // Creates an instance of the "Game" class and calls the "Play" method if the input was "y" or "yes"
    if (input.compareToIgnoreCase("yes") == 0 || input.compareToIgnoreCase("y") == 0 ) {
      System.out.println("Playing Hangman");
      Game hangman = new Game();
      hangman.Play();
    } else {
      System.out.println("Not playing hangman");
    }
    // Asks the user if they want to add a word
    Scanner addWordInput = new Scanner(System.in);
    System.out.println("Type Y or YES to add a new word to the word list: ");

    if (addWordInput.hasNextLine()) {
      input = addWordInput.nextLine();
    } else {
      addWordInput.close();
    }
    // Calls the "addWord" method if the input was "y" or "yes"
    if (input.compareToIgnoreCase("yes") == 0 || input.compareToIgnoreCase("y") == 0 ) {
      addWord();
    } else {
      System.out.println("Not adding a word");
    }
    System.out.println("Goodbye");
  }

  // Adds a word to the wordSource file
  public static void addWord() {
    // Variable setup
    File wordSource = new File("wordSource.txt");
    ArrayList<String> wordList = new ArrayList<String>();
    ArrayList<String> oldDataList = new ArrayList<String>();
    ArrayList<String> newDataList = new ArrayList<String>();
    // Adds each line of the file to oldDataList, populates wordList, and displays the current words
    try (Scanner reading = new Scanner(wordSource)) {
      System.out.println("The current words are: ");
      while (reading.hasNextLine()) {
        String data = reading.nextLine();
        String[] miniList = data.split("[,]");
        for (String word : miniList) {
          wordList.add(word.toLowerCase());
        }
        oldDataList.add(data);
        System.out.println(data);
      }
    } catch (FileNotFoundException e) {
      System.out.println("An error occurred.");
      e.printStackTrace();
    }
    // Asks the user what word to add
    Scanner addWordInput = new Scanner(System.in);
    System.out.println("Type the word you want to add: ");
    String input = "";

    if (addWordInput.hasNextLine()) {
      input = addWordInput.nextLine().toLowerCase();
    } else {
      addWordInput.close();
    }
    // Checks if the input is already in wordList
    while (wordList.contains(input) == true) {
      System.out.println("Please type a different word: ");
      input = addWordInput.nextLine().toLowerCase();
    }
    // Adds the input to a line of data and adds each line to newDataList
    if (wordList.contains(input) == false) {
      for (int i = 0; i <= oldDataList.size(); i++) {
        String data = "";
        if (i < oldDataList.size()) {
          data = oldDataList.get(i);
        }
        int newDataLength = data.length() + input.length() + 1;
        // Puts the input in the first line that won't go over 100 characters by adding it
        if ((newDataLength) <= 100 && wordList.contains(input) == false && data.compareTo("") != 0) {
          data = data + "," + input;
          wordList.add(input);
          System.out.println("The word was added to line " + (i + 1));
        } else if (data.compareTo("") == 0 && newDataLength <= 100 && wordList.contains(input) == false) {
          data = input;
          wordList.add(input);
          System.out.println("The word was added to line " + (i + 1));
        }
        // Adds the line to newDataList
        if (newDataList.contains(data) == false) {
          newDataList.add(data);
        }
      }
    }
    // Adds each line in newDataList to the file
    try (FileWriter writing = new FileWriter(wordSource)) {
      for (String data : newDataList) {
        if (data.equalsIgnoreCase("") == false) {
          writing.write(data + "\n");
        }
      }
    } catch (IOException e) {
      System.out.println("An error occurred.");
      e.printStackTrace();
    }
    // Asks if the user wants to add another word
    Scanner addMoreInput = new Scanner(System.in);
    System.out.println("Type Y or YES if you want to add another word to the word list: ");

    if (addMoreInput.hasNextLine()) {
      input = addMoreInput.nextLine();
    } else {
      addMoreInput.close();
    }
    // Calls the addWord method if the user wanted to add another word
    if (input.compareToIgnoreCase("yes") == 0 || input.compareToIgnoreCase("y") == 0 ) {
      addWord();
    } else {
      System.out.println("Not adding a word");
    }
  }

}