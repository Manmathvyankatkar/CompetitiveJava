public class SwapValues {
    public static void main(String[] args) {
        swapValue(10,5);
    }

    public static void swapValue(int x, int y) {

        x = x + y;
        y = x - y;
        x = x - y;

        System.out.println("Value of x : "+x);
        System.out.println("Value of x : "+y);

    }
}


