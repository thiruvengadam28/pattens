import java.util.*;
public class exin {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        //int x=1;
        for (int i=0;i<n;i++){
            for (int j=i;j<n;j++){
                System.out.print( " *");
            }
            System.out.println(" ");
        }
    }
    
}
