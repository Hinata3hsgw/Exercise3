import java.util.Random;
public class HeadsOrTails {
    public static void main(String[] args){
        Random r = new Random();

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
            System.out.println("You won!");
        }else System.out.println("You lost!");
    }

}
