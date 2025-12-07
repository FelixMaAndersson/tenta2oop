import java.util.Scanner;

public class WarmUp {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {

            int num = sc.nextInt();

            if (num < 0) {

                throw new RuntimeException();

            } else if (num > 10) {

                throw new IllegalArgumentException();

            }

        } catch (IllegalArgumentException ex) {

            ex.getMessage();
        
        } catch (RuntimeException e) {
        
            e.printStackTrace();
        
        }
    }
}