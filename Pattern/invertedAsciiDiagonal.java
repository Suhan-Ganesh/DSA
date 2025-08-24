public class invertedAsciiDiagonal{
    public static void main(String[] args) {
        for(int i=5;i>0;i--){
            for(int j=0;j<=i-1;j++)
                System.out.print((char)(65+j));
        System.out.println("");
        }
    }
}
