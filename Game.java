import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Game {

  // Class constructer
  public Game() {

  }

  // Starts the game
  public void Play() {
    // Main variable setup part 1
    File wordSource = new File("wordSource.txt");
    File gameRecords = new File("gameRecords.txt");
    ArrayList<String> wordList = new ArrayList<String>();
    // Gets evry word from wordSource
    try (Scanner reading = new Scanner(wordSource)) {
      while (reading.hasNextLine()) {
        String data = reading.nextLine();
        String[] miniList = data.split("[,]");
        for (String word : miniList) {
          wordList.add(word.toLowerCase());
        }
      }
    } catch (FileNotFoundException e) {
      System.out.println("An error occurred.");
      e.printStackTrace();
    }
    // Main variable setup part 2
    ArrayList<String> usedLetters = new ArrayList<String>();
    ArrayList<String> incorrectLetters = new ArrayList<String>();
    ArrayList<String> arrayWord = new ArrayList<String>();
    ArrayList<String> workingWord = new ArrayList<String>();
    ArrayList<String> incorrectWords = new ArrayList<String>();
    int guesses = 0;
    boolean isHanged = false;
    boolean done = false;
    // Gets a random word
    int randomNum = (int)(Math.random() * wordList.size());
    String chosenWord = wordList.get(randomNum);
    // Adds the letters of chosenWord to arrayWord and adds one underscore to workingWord for each letter
    String[] splitWord = chosenWord.split("");
    for (int i = 0; i < chosenWord.length(); i++) {
      arrayWord.add(splitWord[i]);
      workingWord.add(i, "_");
    }
    // The gameplay loop
    while (done == false) {
      // Loop only variable setup
      int same = 0;
      int incorrectGuesses = incorrectWords.size() + incorrectLetters.size();
      // Checks if the amount of correct letters is equal to the amount of letters in the chosen word
      for (int i = 0; i < arrayWord.size(); i++) {
        String arrayLetter = arrayWord.get(i);
        String workingLetter = workingWord.get(i);
        char one = arrayLetter.charAt(0);
        char two = workingLetter.charAt(0);
        if (one == two) {
          same += 1;
        }
      }
      // Checks if one of the end conditions has been met
      if (same == chosenWord.length()) {
        done = true;
      } else if (incorrectGuesses == 8) {
        isHanged = true;
        done = true;
      } else {
        // Checks how many incorrect guesses have been made and prints the correct line
        if (incorrectGuesses == 0) {
          System.out.print("______\n     |\n     |\n     |\n     |\n     |\n     |  ");
        } else if (incorrectGuesses == 1) {
          System.out.print("______\n |   |\n     |\n     |\n     |\n     |\n     |  ");
        } else if (incorrectGuesses == 2) {
          System.out.print("______\n |   |\n |   |\n     |\n     |\n     |\n     |  ");
        } else if (incorrectGuesses == 3) {
          System.out.print("______\n |   |\n |   |\n O   |\n     |\n     |\n     |  ");
        } else if (incorrectGuesses == 4) {
          System.out.print("______\n |   |\n |   |\n O   |\n |   |\n     |\n     |  ");
        } else if (incorrectGuesses == 5) {
          System.out.print("______\n |   |\n |   |\n O   |\n/|   |\n     |\n     |  ");
        } else if (incorrectGuesses == 6) {
          System.out.print("______\n |   |\n |   |\n O   |\n/|\\  |\n     |\n     |  ");
        } else if (incorrectGuesses == 7) {
          System.out.print("______\n |   |\n |   |\n O   |\n/|\\  |\n/    |\n     |  ");
        }
        // Prints the current progress of the word and all the letters the player's guessed incorectly
        printArray(workingWord);
        System.out.print("Wrong letters: ");
        printArray(incorrectLetters);
        // Asks if the player want to guess a letter or the entire word, gets an input
        Scanner guessInput = new Scanner(System.in);
        System.out.println("Type LETTER or L if you want to guess a letter. Type WORD or W if you want to guess the word: ");
        String input = "";

        if (guessInput.hasNextLine()) {
          input = guessInput.nextLine().toLowerCase();
        } else {
          guessInput.close();
        }
        // Checks if the input is valid
        while (input.equalsIgnoreCase("word") != true && input.equalsIgnoreCase("letter") != true && input.equalsIgnoreCase("w") != true && input.equalsIgnoreCase("l") != true) {
          System.out.println("Type LETTER or L if you want to guess a letter. Type WORD or W if you want to guess the word: ");
          input = guessInput.nextLine().toLowerCase();
        }
        // Calls the "guessWord" method if the input was "word" or "w", calls the "guessLetter" method if the input was "letter" or "l"
        if (input.equalsIgnoreCase("word") || input.equalsIgnoreCase("w")) {
          guesses ++;
          done = guessWord(chosenWord, incorrectWords, workingWord);
        } else if (input.equalsIgnoreCase("letter") || input.equalsIgnoreCase("l")) {
          guesses ++;
          guessLetter(usedLetters, arrayWord, workingWord, incorrectLetters);
        }
      }
    }
    // Calls the "finishGame" method
    if (done == true) {
      finishGame(gameRecords, chosenWord, usedLetters, isHanged, incorrectLetters, workingWord, guesses, incorrectWords);
    }
  }

  // Gets and checks the input letter
  public void guessLetter(ArrayList<String> usedLetters, ArrayList<String> arrayWord, ArrayList<String> workingWord, ArrayList<String> incorrectLetters) {
    // Gets the letter
    Scanner userInput = new Scanner(System.in);
    System.out.println("Type your guess: ");
    String input = "";
    Pattern allowed = Pattern.compile("[q|w|e|r|t|y|u|i|o|p|a|s|d|f|g|h|j|k|l|z|x|c|v|b|n|m]", Pattern.CASE_INSENSITIVE);
    Matcher finalInput = allowed.matcher(input);

    if (userInput.hasNextLine()) {
      input = userInput.nextLine().toLowerCase();
      finalInput = allowed.matcher(input);
    } else {
      userInput.close();
    }
    // Checks if the input is valid
    while (finalInput.find() != true || 1 < input.length()) {
      System.out.println("Type your guess: ");
      input = userInput.nextLine().toLowerCase();
      finalInput = allowed.matcher(input);
    }
    // Checks if the letter is in the word
    if (usedLetters.contains(input) == false) {
      usedLetters.add(input);
      if (arrayWord.contains(input) == true) {
        for (int i = 0; i < arrayWord.size(); i++) {
          String arrayLetter = arrayWord.get(i);
          char one = arrayLetter.charAt(0);
          char two = input.charAt(0);
          if (one == two) {
            arrayWord.set(i, input.toUpperCase());
            workingWord.set(i, input.toUpperCase());
          }
        }
      } else {
        incorrectLetters.add(input);
      }
    } else {
      System.out.println("You have already guessed this letter.");
    }
  }

  // Gets and checks the input word
  public boolean guessWord(String chosenWord, ArrayList<String> incorrectWords, ArrayList<String> workingWord) {
    // Gets the word
    Scanner guessWordInput = new Scanner(System.in);
    printArray(workingWord);
    System.out.println("Type your guess: ");
    String input = "";

    if (guessWordInput.hasNextLine()) {
      input = guessWordInput.nextLine().toLowerCase();
    } else {
      guessWordInput.close();
    }
    // Checks if the input is valid or in the arrayList incorrectWords
    while (input.length() != chosenWord.length() || incorrectWords.contains(input)) {
      printArray(workingWord);
      System.out.println("Please type a different word: ");
      input = guessWordInput.nextLine().toLowerCase();
    }
    // Returns the result
    if (input.compareToIgnoreCase(chosenWord) == 0) {
      return true;
    } else {
      incorrectWords.add(input);
      return false;
    }
  }

  // Displays the results of the game, adds the record of the game to the gameRecords file, and asks the player if they want to play again
  public void finishGame(File gameRecords, String chosenWord, ArrayList<String> usedLetters, boolean isHanged, ArrayList<String> incorrectLetters, ArrayList<String> workingWord, int guesses, ArrayList<String> incorrectWords) {
    // Displays the results of the game
    if (isHanged) {
      System.out.print("______\n |   |\n |   |\n O   |\n/|\\  |\n/ \\  |\n     |  ");
      printArray(workingWord);
      System.out.println("\nGame Over. You Lose... :(");
    } else {
      System.out.print("______\n     |\n     |\n     |\n\\O/  |\n |   |\n/ \\  |  " + chosenWord.toUpperCase() + "\nGame Over. You Win!!! :)\n");
    }
    // Attempts to create the game records file
    try {
      if (gameRecords.createNewFile()) {
        System.out.println("File created: " + gameRecords.getName());
        try (FileWriter writing = new FileWriter(gameRecords)) {
          writing.write("Word|Hanged|Total Guesses|Wrong Letters|All Letters|Wrong Words|Date|Time");
        } catch (IOException e) {
          System.out.println("An error occurred.");
          e.printStackTrace();
        }
      } else {
        System.out.println("File already exists. Commencing to save data");
      }
    } catch (IOException e) {
      System.out.println("An error occurred.");
      e.printStackTrace();
    }
    // Adds the record of the game to the file
    try (FileWriter writing = new FileWriter(gameRecords, true)) {
      LocalDateTime dateTime = LocalDateTime.now();
      DateTimeFormatter formatter = DateTimeFormatter.ofPattern("E, MMM dd yyyy|HH:mm:ss");
      String formattedDateTime = dateTime.format(formatter);
      writing.write("\n" + chosenWord + "|" + isHanged + "|" + guesses + "|" + incorrectLetters + "|" + usedLetters + "|" + incorrectWords + "|" + formattedDateTime);
    } catch (IOException e) {
      System.out.println("An error occurred.");
      e.printStackTrace();
    }
    // Asks the player if they want to play again
    Scanner startInput = new Scanner(System.in);
    System.out.println("Type Y or YES to play again: ");
    String input = "";

    if (startInput.hasNextLine()) {
      input = startInput.nextLine();
    } else {
      startInput.close();
    }
    // Calls the "Play" method if the input was "y" or "yes"
    if (input.compareToIgnoreCase("yes") == 0 || input.compareToIgnoreCase("y") == 0 ) {
      System.out.println("New round started");
      Play();
    } else {
      System.out.println("No longer playing hangman");
    }
  }

  // Prints the inputed array
  public void printArray(ArrayList<String> array) {
    for (int i = 0; i < array.size(); i++) {
      System.out.print(array.get(i));
    }
    System.out.print("\n");
  }
}