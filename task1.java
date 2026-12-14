import java.util.Scanner;
public class task1{
    static int calls=0;

    static int sumDigits(int n,int b){
        calls++;
        if(n==0){
            return 0;
        }
        if(n<1){
            return sumDigits(-n,b);
        }
        return (n%b)+ sumDigits (n/b,b);
    }

    public static void main(String[] args){
        Scanner in=new Scanner (System.in);
        if(!in.hasNextInt()){System.out.println("Error: n must be an integer");
            return;}
        int n=in.nextInt();
        if(!in.hasNextInt()){System.out.println("Error: b must be an integer");
            return;}
        int b=in.nextInt();
        if(b<2){
            System.out.println("Wrong Input");
            return;
        }
        System.out.println(sumDigits(n,b)+" (calls: "+ calls+")");
    }
}