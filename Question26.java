import java.util.Scanner;

class Question26 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String correct = "admin123";

        for(int i = 1; i <= 3; i++) {

            String password = sc.nextLine();

            if(password.equals(correct)) {
                System.out.println("Login Successful");
                return;
            }
        }

        System.out.println("Account Locked");
    }
}