package d4;

public class ScoreTools {

    static int max(int... scores){
        if(scores.length == 0){
            throw new IllegalArgumentException("No scores given");
        }
        int highest = scores[0];

        for(int x: scores){
            if(highest <x){
                highest = x;
            }
        }
        return highest;

    }

    static void addBonus(int[] scores, int bonus){
        for(int i=0;i<scores.length;i++) {
            scores[i] = scores[i] + bonus;
        }
    }

    static int[] withBonus(int[] scores, int bonus){

        int[] boosted = new int[scores.length];
        for(int i = 0; i< boosted.length; i++) {
            boosted[i] = scores[i] + bonus;
        }
        return boosted;

    }
    static void print(int[] arr){
        System.out.print("[");
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]);
            if(i != arr.length-1){
                System.out.print(", ");
            }

        }
        System.out.println("]");
    }

    public static void main(String[] args){
        int[] arr = {20, 30 ,40};
        System.out.println(max(10, 20, 30)); // prints 30
        System.out.println(max(arr)); // prints 40
        //System.out.println(max()); // No scores given


        addBonus(arr, 2);
        print(arr); // prints [22, 32, 42]
        int[] a = withBonus(arr,2);
        print(a); // prints [24, 34, 44]

        print(arr); // prints [22, 32, 42]



    }
}
