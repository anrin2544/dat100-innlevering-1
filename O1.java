import static java.lang.Math.*;

public class O1 {
    public static void main(String[] args) {
        int bruttoinntekt = 700000;
        double trinnskatt = 0;

        if(217400<bruttoinntekt){
        trinnskatt+=(min(bruttoinntekt,306050)-217400)*0.017;
        }
        if(306050<bruttoinntekt){
        trinnskatt+=(min(bruttoinntekt,697150)-306050)*0.04;
        }
        if(697150<bruttoinntekt){
        trinnskatt+=(min(bruttoinntekt,942400)-697150)*0.137;
        }
        if(942400<bruttoinntekt){
        trinnskatt+=(min(bruttoinntekt,1410750)-942400)*0.167;
        }
        if(bruttoinntekt>1410750){
        trinnskatt+=(bruttoinntekt-1410750)*0.177;
        }
    
        System.out.println("Trinnskatt : " + trinnskatt + "kr");   
    }
}