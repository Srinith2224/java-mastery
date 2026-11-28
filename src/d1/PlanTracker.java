package d1;

public class PlanTracker {
    public static void main(String[] args) {
        String name = "Srinith";
        int totalDays = 76;
        int doneDays = 1;
        int leftDays = totalDays - doneDays;
        double percentage = (doneDays * 100.0) / totalDays;

        System.out.println(name + " has " + leftDays + " teach days left.");
        System.out.println("Progress: " + percentage + "%");
    }
}