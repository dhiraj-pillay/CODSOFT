
package number.game;
import java.util.Random;
import java.util.Scanner;
 
public class NumberGame {

    public static void main(String[] args) {
     
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        int randomno = random.nextInt(100) + 1;
        int guessnumber = 0; 
        int totaluserattempts = 0; 
        

        System.out.println("Welcome to Number Guessing Game!");
        System.out.println("I have selected a number between 1 and 100.");
        System.out.println("Try to guess it and enjoy this game\n");
        
        
        while (guessnumber != randomno) {
            System.out.print("Enter your guess: ");
            guessnumber = scanner.nextInt();
             totaluserattempts++;
             
             if(totaluserattempts >= 5){
             
                 System.out.println("game is over");
                 System.out.println("you lost your attempts please start new game");
                 
                 break;
            }
        
            if (guessnumber == randomno) {
                System.out.println("Congratulations! You guessed the correct number.");
                System.out.println("Total attempts: " +  totaluserattempts);
                
                int totalAttempts = 5; 
               int score = totalAttempts - totaluserattempts;
               System.out.println("Your score for this round: " + score);

            } 
            else if (guessnumber > randomno) {
                System.out.println("Number is Too High! Try again.");
            } 
            else {
                System.out.println("Number is Too Low! Try again.");
            }
        }
        System.out.print("Do you want to play again? (yes/no): ");
        String userchoice = scanner.next();

        if(userchoice.equalsIgnoreCase("yes")) {
    
         main(null);  
         
        }

        System.out.println("Thank you for playing!");

    }
}

  
    

