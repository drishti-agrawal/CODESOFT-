import java.util.*;
public clas NumberGame{
  public static void main(String[]agrgs){
    Scanner sc = new Scanner(System.in);
    System.out.println("Welcome to the Number Guessing Game!")
    int totalScore=0;
    boolean playAgain = true;
    while (playAgain){
      int number = random.nextInt(100)+1;
      int attemps = 0;
      int maxAttemps=10;
      System.out.println("\nl have generated a number between 1 to 100");
      System.out.println("You have" + maxAttemps+ "attemps to guess it");
      boolean guessedCorrectly = false;
      while(attemps<maxAttemps){
        System.out.print("\n Enter your guess:");
        int guess = sc.nextInt();
        attemps++;
        if(guess == number){
          System.out.println("Correct! You guessed the number in" + attemps + "attemps.");
          int score = (maxAttemps-attemps + 1)*10;
          totalScore += score;
          System.out.println("Your score for this round:" + score);
          guessedCorrectly = true;
          break;
        }
        else if(guess > number){
          System.out.println("Too Low! Try again.");
        }
      }
      if(!guessedCorrectly){
        System.out.println("\nYou couldn't guess the number.");
        System.out.println("The correct number was: " + number);
      }
       System.out.println("\nYour Total Score so far:" + totalScore);
      System.out.print("\nYour Total Score so far:" +" totalScore);
      System.out.print("\nDo you want to play again?(yes/no):");
      String choice = sc.next().toLowerCase();

    if(!choice.equals("yes")){
      playAgain = false;
    }
    }
    System.out.println("\nFinal Score:" + totalScore);
    System.out.println("Thanks for playing!");
    sc.close();
  }
}
