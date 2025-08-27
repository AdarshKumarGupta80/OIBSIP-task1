import java.util.Random;
import java.util.Scanner;

public class numguess {

    public static void main(String[] args) {
         int num,scr=5,roundnum=1;int m=0;
        Scanner sc = new Scanner(System.in);
        Random random = new Random();
        System.out.println("!! WELCOME TO THE NUMBER GUESSING GAME !! ");
        System.out.println("You Will Get 5 Attempts To Guess The Numbers ");
        System.out.println("You Can Only Enter The Numbers Between 1 to 100 ");
        int rannum = random.nextInt(100) + 1;

        for (int i = 1; i <= 5; i++) {
            System.out.println("Round " + roundnum + " Attempt " + i );
            System.out.print("Enter The Number = ");
            num = sc.nextInt();
            if (num >= 1 && num <= 100) {
                if(num>rannum)
                {
                    System.out.println("!! Guessed Number was high !! ");
                    scr--;
                }
                else if(num<rannum)
                {
                    System.out.println("!! Guessed Number was low !! ");
                    scr--;
                }
                else{
                    System.out.println("!! Guessed Number Matched !! ");
                    m++;
                }
                if (m==1||i==5){
                    System.out.println("-------> The Actual Number is = "+rannum+" <-------");
                    System.out.println( "NUMBER OF Attempt " + (i));
                    if(i==5&&m==0){
                        System.out.println("AND YOUR CURRENT SCORE IS 0 OUT OF 50");
                    }else {
                        System.out.println("AND YOUR CURRENT SCORE IS " + scr * 10 + " OUT OF 50");
                    }
                    System.out.println("Do You Want To Continue The Next Round (yes OR no) ");
                    String input = sc.next().toLowerCase();
                    if (input.equals("yes")) {
                         rannum = random.nextInt(100) + 1;
                        i=0;roundnum++;scr=5;m=0;
                    } else if (input.equals("no")) {
                        System.out.println("!! THANKS FOR PLAYING !!");
                        System.exit(0);

                    } else {
                        System.out.println("Invalid input.");
                        System.exit(0);
                    }
                }

            } else {
                System.out.println(" Please Enter The Number Between 1 to 100");
                i--;
            }
        }
    }
}
