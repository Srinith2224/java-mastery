package d5;

public class Recall {
    public static void main(String[] args) {
        int total = 10;
        total = total + 5;        // ← breakpoint here, this line is highlighted
        System.out.println(total);
    }
}
