public class asciiDiagonal{
    public static void main(String[] args) {
        for(int i=1;i<=5;i++){
            for(int j=0;j<=i-1;j++)
                System.out.print((char)(65+j));
        System.out.println("");
        }
    }
}
