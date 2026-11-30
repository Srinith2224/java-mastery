package d3;

import java.util.Scanner;

public class StudyStats {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter totalDays");
        int totalDays = sc.nextInt();


        if (totalDays <= 0) {
            throw new IllegalArgumentException("totalDays cannot be less than or equal to zero");
        }

        System.out.println("Enter doneDays");
        int doneDays = sc.nextInt();

        if (doneDays < 0) {
            throw new IllegalArgumentException("doneDays cannot be negative");
        }
        if (doneDays > totalDays) {
            throw new IllegalArgumentException("doneDays cannot be greater than totalDays");
        }

        double percentage = (doneDays * 100.0) / totalDays;
        percentage = Math.round(percentage * 10) / 10.0;
        System.out.println(percentage + "%");

        int levelIndex = (int) percentage / 25;

        String level = switch (levelIndex) {
            case 0 -> "Foundations";
            case 1 -> "Core Java";
            case 2 -> "Spring";
            case 3 -> "Final stretch";
            case 4 -> "Done";
            default -> "Invalid input";
        };
        System.out.println(level);


        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < totalDays; i++) {
            if (i != 0 && i % 10 == 0) {
                sb.append("|");
            }
            if (i < doneDays) {
                sb.append("#");
            } else {
                sb.append(".");
            }


        }

        String progressBar = sb.toString();
        System.out.println(progressBar);

        String a = "D" + doneDays;
        String b = "D2";
        System.out.println(a == b); //false - because a is built at runtime and b is literal in the pool
        System.out.println(a.equals(b)); //true - because same text
    }


}
