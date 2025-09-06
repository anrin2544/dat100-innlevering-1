public class O3 {
    public static void main(String[] args) {
        int n=5;
        int x=1;
        int a=n;

        if(n>0){
            for(int i=1; i<=a; i++){
                x = x * n;
                n--;
            }
        System.out.println(x);
        }
    }

}
