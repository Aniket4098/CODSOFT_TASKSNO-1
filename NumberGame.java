package CodSoft_Tasks;
import java.util.*;

public class NumberGame {

	public static void main(String[] args) {
		
      Scanner sc=new Scanner(System.in);
      
    Random random= new Random();
    int number=random.nextInt(100)+1;
    int guess;
    int attempts=0;
    System.out.println("Welcome to Number Guessing Game!");
    do {
    	System.out.print("Enter your guess (1-100): ");
        guess=sc.nextInt();
        if(guess>number) {
        	System.out.println("Too High!..");
        	attempts++;
        }
        else if(guess<number) {
        	System.out.println("Too Low!..");
        	attempts++;
        }
        else {
        	System.out.println("Congratulations! Correct Guess.");
            System.out.println("Attempts: " + attempts);
        }
    }while(guess!=number);
    sc.close();
   
	}

}
