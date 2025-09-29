public class DisplayNumber {
    public static int setNumbers(int num){
        int N = num;
        int N2 = num * num;
        int N3 = num * num * num;
        int N4 = num * num * num * num;
        System.out.printf("%-10s %-10s %-10s %-10s%n", N, N2, N3, N4);
        return num;
    }
    public static void main(String[] args) {
        System.out.printf("%-10s %-10s %-10s %-10s%n", "N", "N2", "N3", "N4");
        for (int num = 0; num <= 5; num++){
            setNumbers(num);
        }
    }
}
