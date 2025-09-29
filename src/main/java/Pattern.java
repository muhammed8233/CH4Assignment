public class Pattern {
    public static int pattern(){
        int count;
        for (count = 1; count <= 7; ++count) {
            if(count % 2 == 0) {
                System.out.print("* ");
            }else{
                System.out.print("");
                }
            System.out.println();
        }
        return count;
    }

    public static void main(String[] args) {
        pattern();
    }
}
