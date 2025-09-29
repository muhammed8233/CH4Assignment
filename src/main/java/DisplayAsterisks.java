public class DisplayAsterisks {
    public static void main(String[] args){



        for(int i = 0; i <= 3; i++) {
            for (int j = i; j <= 5; j++) {
                System.out.print("  ");
            }
            for (int k = 1; k <= (2 * i - 1); k++) {
                System.out.print("* ");
            }
            System.out.println();
        }
       for(int i = 0; i < 4; i++){
           print();
       }
    }
    public static void print(){
        System.out.println("          *");
    }
}

