public class Ascii{
    public static void main(String[] args) {
        int n = 5 ;
        for(int i=1;i<=n;i++){
            for(int j=0;j<=i-1;j++)
                System.out.print((char)(65+(i))+" ");
        System.out.println("");
        }
    }
}
