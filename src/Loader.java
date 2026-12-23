import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

public class Loader {

    public static ArrayList<Activity> load(String fileName) throws FileNotFoundException {
        ArrayList<Activity> activities = new ArrayList<>();
        Scanner in = new Scanner(new File(fileName));
        
        while (in.hasNextLine()) {
        	String line = in.nextLine();
        	
        	if (line.isBlank()) {
        		continue;
        	}
        	
            String[] parts = line.split(",");

            Activity activity = findActivity(activities, parts[0]);
            if (activity == null) {              // first time seeing it
                activity = new Activity(parts[0]);
                activities.add(activity);
            }

            Option option = findOption(activity, parts[1]);
            if (option == null) {
                option = new Option(parts[1]);
                activity.addOption(option);
            }

            int start = Scheduler.parseTime(parts[3]);
            int end = Scheduler.parseTime(parts[4]);
            option.addBlock(new TimeBlock(parts[2], start, end));
        }
        in.close();
        return activities;
    }

    private static Activity findActivity(ArrayList<Activity> activities, String name) {
        for (Activity activity : activities) {
        	if (activity.getName().equals(name)) {
        		return activity;
        	}
        }
        return null;
    }

    private static Option findOption(Activity activity, String name) {
        for (Option option : activity.getOptions()) {
        	if (option.getName().equals(name)) {
        		return option;
        	}
        }
        return null;
    }
}