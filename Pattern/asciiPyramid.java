public class asciiPyramid{
    public static void main(String[] args) {
        int n = 4;
        for(int i=1;i<=n;i++){
            for(int j=i;j<5;j++)
                System.out.print(" ");
            for(int j=0;j<=i-1;j++)
                System.out.print((char)(65+j));
            for(int j=i;j>1;j--)
                System.out.print((char)(65+j-2));
        System.out.println("");
        }
    }
}
