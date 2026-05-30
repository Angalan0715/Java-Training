import java.util.Scanner;

class Question27 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int age = sc.nextInt();

        if(age < 5) {
            System.out.println("Free Ticket");
        }
        else if(age <= 18) {
            System.out.println("Child Ticket");
        }
        else {
            System.out.println("Adult Ticket");
        }
    }
}