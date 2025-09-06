import java.util.Scanner;

public class O2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        for(int i=1; i<=10; i++){
            System.out.print("Poengsum: ");
            int poengsum = input.nextInt();

            if(poengsum>=0 && poengsum<=39){
                System.out.println("F");
            }
            else if(poengsum<=49){
                System.out.println("E");
            }
            else if(poengsum<=59){
                System.out.println("D");
            }
            else if(poengsum<=79){
                System.out.println("C");
            }
            else if(poengsum<=89){
                System.out.println("B");
            }
            else if(poengsum<=100){
                System.out.println("A");
            }
            else{
                System.out.println("Ugyldig poengsum");
                i--;
            }
        }
        input.close();
    }
}
