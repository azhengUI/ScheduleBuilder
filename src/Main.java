import java.io.FileNotFoundException;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) throws FileNotFoundException {
        Scheduler scheduler = new Scheduler();
        for (Activity activity : Loader.load("schedule.txt")) {
            scheduler.addActivity(activity);
        }

        ArrayList<ArrayList<Option>> schedules = scheduler.findSchedules();
        schedules.sort((s1, s2) -> scheduler.score(s1, 1, 1) - scheduler.score(s2, 1, 1));

        for (ArrayList<Option> schedule : schedules) {
            for (Option option : schedule) {
                System.out.print(option.getName() + " ");
            }
            System.out.println("| ends " + Scheduler.formatTime(scheduler.latestEnd(schedule))
                    + " | gaps " + scheduler.totalGap(schedule) + " min");
        }
    }
}