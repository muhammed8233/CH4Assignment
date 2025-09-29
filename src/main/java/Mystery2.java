public class Mystery2 {


    public static int mystery(){
        int count = 0;
        while (count <= 20){
            System.out.println(count % 3 == 1 ? "########" : "++++++++");
            ++count;
        }
        return count;
    }
    public static void main(String[] args) {
     mystery();
    }
}
