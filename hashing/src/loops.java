import java.util.*;
class loop{
    public static void main(String[] args){

        Scanner reader = new Scanner(System.in);
//        for(int counter = 0; counter<=10;counter++){
//            System.out.println(counter);

//        int i = 0;
//        while(i<=10){
//            System.out.println(i);
//            i++;


//        int n = 5;
//        int sum = 0;
//        for(int i = 0; i<=n;i++){
//            sum +=i;
//        }
//        System.out.print(sum);

        int n = reader.nextInt();

        for (int i = 0; i <= 12; i++){
            System.out.println(n +" * "+ i + " = "+n*i);
        }
    }
}