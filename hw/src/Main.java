public class Main {
    public static void main(String[] args) {

        int boy = 5;
        char star = '*';

        for (int i = 0; i < boy; i++) {
            for (int j = 0; j <= i; j++) {
                System.out.print(star);
            }
            System.out.println();
        }

        //

        System.out.println();

        //

        for (int i = boy; i > 0; i--) {
            for (int j = 0; j < i; j++) {
                System.out.print(star);
            }
            System.out.println();
        }
        for (int i = 0; i < boy; i++) {
            for (int d = 0; d < boy - i - 1; d++) {
                System.out.print(" ");
            }
            for (int j = 0; j < i*2+1; j++) {
                System.out.print(star);
            }
            System.out.println();
            }
    }
}