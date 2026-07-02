import java.util.Random;
import java.util.Scanner;
public class HeadsOrTails {
    public static void main(String[] args){
        Random r = new Random();
        Scanner sc = new Scanner(System.in);

        System.out.println("Who are you?");
        System.out.print("> ");

        String name = sc.nextLine();

        System.out.println("Hello, "+name+"!");

        int heads = 0;
        int tails = 0;

        System.out.println("Tossing a coin...");

        for(int i = 1; i <= 3; i++){
            System.out.print("Round "+i+": ");
            int coin = r.nextInt(2);//0 or 1
            if(coin == 0){
                System.out.println("Heads");
                heads++;
            }else{
                System.out.println("Tails");
                tails++;
            }
        }
        System.out.println("Heads: "+heads+", Tails: "+tails);
        if(heads > tails){
            System.out.println(name+" won!");
        }else System.out.println(name+" lost!");
    }

}
