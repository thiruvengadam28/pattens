import java.util.Scanner;

public class charpat {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        for(int i=1;i<=n;i++){
            char c='A';
            for(int j=i;j<=n;j++){
                System.out.print(j);
                c++;
            }
            System.out.println();
    }
}
}

    

