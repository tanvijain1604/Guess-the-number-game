import java.util.Random;
import java.util.Scanner;
class Game{
    int r;
    int s;
    Game(int r,int s){
        this.r = r;
        this.s = s;
    }
    public void play(){
        if(r>s){
            System.out.println("The no. you guessed is less than the answer \n you loose!");
        }
        else if(r==s){
            System.out.println("Alas you guessed correct you won");
        }
        else{
            System.out.println("The no. you guessed is greater than the answer \n you loose!");
        }
    }
}
public class Main{
    public static void main(String[] args) {
        Random rand = new Random();
        int r = rand.nextInt(100);
        Scanner sc = new Scanner(System.in);
        System.out.println("Guess a no. between 1-99");
        int s = sc.nextInt();
        Game player1 = new Game(r,s);
        player1.play();
    }
}