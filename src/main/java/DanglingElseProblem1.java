public class DanglingElseProblem1 {
    public static void main(String[] args) {
        value();
        number();
    }
    public static int value(){
        int x = 6;
        int y = 7;

        if (x > 5) {
            if (y > 5)
                System.out.println("x and y are > 5");
            else
                System.out.println("x is <= 5");
        }
        return y;
    }

    public static int number() {
        int y = 3;
        int x = 5;

        if (x > 5) {
            if (y > 5)
                System.out.println("x and y are > 5");
        } else {
            System.out.println("x is <= 5");

        }
        return x;
    }
}