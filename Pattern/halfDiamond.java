public class halfDiamond{
    public static void main(String[] args) {
        for(int i=1;i<=5;i++){
            for(int k=i;k>0;k--)
                System.out.print("*");
        System.out.println("");
        }
        for(int i=4;i>=1;i--){
            for(int k=i;k>0;k--)
                System.out.print("*");
        System.out.println("");  
        }  
    }
}