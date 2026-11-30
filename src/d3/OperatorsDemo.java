package d3;

public class OperatorsDemo {
    public static void main(String[] args){
        int i=5;
        int j = i++ + ++i;
        System.out.println(i + " "+ j);

        System.out.println(7 % 3);
        System.out.println(-7 % 3);
        System.out.println(7 / -2);

        System.out.println(1 + 2 + "3");
        System.out.println("1" + 2 + 3);
        System.out.println('a' + 'b' + "c");

        int x = 0;
        if(x!=0 && 10/x >1){
            System.out.println("inside");
        }
        System.out.println("line 8 reached");

        boolean r = (x!=0) & (10/x>1);
        System.out.println(r);


    }
}
