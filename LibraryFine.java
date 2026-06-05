public class LibraryFine {

    static double calculateFine(int daysLate) {
        return daysLate * 5;
    }

    static void displayFine(double fine) {
        System.out.println("Fine Amount = " + fine);
    }

    public static void main(String[] args) {
        double fine = calculateFine(7);
        displayFine(fine);
    }
}