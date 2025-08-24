public class numberDiagonal{
    public static void main(String[] args) {
        for(int i=0;i<5;i++){
            for(int j=1;j<=i+1;j++)
                System.out.print((i+j)%2+" ");
        System.out.println("");
        }
    }
}