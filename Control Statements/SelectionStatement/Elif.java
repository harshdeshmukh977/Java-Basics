import java.util.Scanner;
public class Elif{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your age");
        int age = sc.nextInt();

        if(age <= 10){
            System.out.println("You are children");
        }
        else if(10<age && age<19){
            System.out.println("You are Teenager");

        }
        else{
            System.out.println("yor are now adult");
        }
        
    }
}