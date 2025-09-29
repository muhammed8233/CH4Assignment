public class DanglingElseProblem2 {
    public static int printA(){
        int x = 9;
        int y = 11;

        if (x < 10){
            if(y > 10)
                System.out.println("*****");
        else
            System.out.println("#####");
            System.out.println("$$$$$");
        }
        System.out.println();
        return x;

    }
    public static int printB(){
        int x = 11;
        int y = 9;

        if (x < 10) {
            if (y > 10)
                System.out.println("*****");
        }else{
            System.out.println("#####");
            System.out.println("$$$$$");
        }

        return y;
    }

    public static void main(String[] args) {
        printA();
        printB();
    }
}
