public class Operators {
    static int x = 10;
    static int y = 10;
    public static void main(String[] args) throws Exception {
        x++;
        print(x);

        y = y + 5;
        print(y);
    }

    public static void print (int x){
        System.out.println("Result:" + x);
    }
}
