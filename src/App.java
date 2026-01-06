import java.util.Scanner;

public class App {

    public static int numGen(int numBase, int numRoof){
        int generatedNum = (int) (Math.random() * (numRoof - numBase + 1) + numBase);
        return generatedNum;
    }

    public static Boolean Guesser(int numBase, int numRoof, int toGuess){
        System.out.println("Enter your guess between " + numBase + " and " + numRoof);
        
        // System.out.println(toGuess); (uncomment this if you want to know the guessed number)
        Scanner takeNum = new Scanner(System.in);
        int guess = takeNum.nextInt();
        if(toGuess == guess){
            System.out.println("You guessed the right number!");
            return true;
        }
        else{
            System.out.println("Try again!! vv");
        }
        return false;
    }

    public static int takeNumRoof(int numBase){
        System.out.println("Enter the number to guess upto");
        Scanner takeNum = new Scanner(System.in);
        int numRoof = 0;
        do { 
            System.out.println("Enter here: vv");
            numRoof = takeNum.nextInt();
        } while (numRoof <= numBase);
        return numRoof;
    }

    public static int takeNumBase(){
        System.out.println("Enter the number to guess from vv");
        Scanner takeNum = new Scanner(System.in);
        int numBase = takeNum.nextInt();
        return numBase;
    }
    public static void main(String[] args) throws Exception {
        
        int numFrom = takeNumBase(); 
        int numUpto = takeNumRoof(numFrom); // make sure the number isnt less than or equal to numFrom
        int toGuess = numGen(numFrom, numUpto);

        while(true){
            Boolean Done = Guesser(numFrom, numUpto, toGuess);
            if(Done){
                break;
            }
        }
    }
}
