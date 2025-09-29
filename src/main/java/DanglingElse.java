public class DanglingElse {

    public static int displayA() {
        int y = 8;
        int x = 5;

        if (y == 8){
            if (x == 5)
                System.out.println("@@@@@");
        else
            System.out.println("#####");
            System.out.println("$$$$$");
            System.out.println("&&&&&");
        }
        return y;
    }
    public static void main(String[] args) {
     displayA();
    }
}
