package d3;

import java.sql.SQLOutput;

public class FlowDemo {
    public static void main(String[] args){
        int day = 3;

        switch (day){
            case 1:
                System.out.println("Mon");
            case 2:
                System.out.println("Tue");
            case 3:
                System.out.println("Wed");
            case 4:
                System.out.println("thur");
            default:
                System.out.println("Other");
        }

        String type = switch (day){
            case 1,7 -> "Weekend";
            case 2,3,4,5,6 -> "Weekday";
            default -> "Invalid";
        };
        System.out.println(type);

        for(int n = 0; n<10; n++){
            if(n%2==0) continue;
            if(n>7) break;
            System.out.print(n + " ");
        }
        System.out.println();

        int count =0;
        while(count<3) count++;
        System.out.println(count);

        int t =10;
        do{
            System.out.println("do ran " + t);
        }while(t<5);


    }
}
