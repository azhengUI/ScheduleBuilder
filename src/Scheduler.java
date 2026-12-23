import java.util.ArrayList;

public class Scheduler {
	private ArrayList<Activity> activities = new ArrayList<>();
	private ArrayList<ArrayList<Option>> schedules;
	
	public void addActivity(Activity activity) {
		activities.add(activity);
	}
	
	public ArrayList<ArrayList<Option>> findSchedules() {
		schedules = new ArrayList<>();
		build(0, new ArrayList<>());
		return schedules;
	}
	
	private void build(int index, ArrayList<Option> chosen) {
		if (index == activities.size()) { 			// every activity has an option
			schedules.add(new ArrayList<>(chosen)); // save a copy
			return;
		}
		
		for (Option option : activities.get(index).getOptions()) {
			if (fits(option, chosen)) {
				chosen.add(option);				 // pick it
				build(index + 1, chosen);		 // go to the next activity
				chosen.remove(chosen.size() - 1);// undo it
			}
		}
	}
	
	private boolean fits(Option option, ArrayList<Option> chosen) {
		for (int i = 0; i < chosen.size(); i++) {
			if (option.conflictsWith(chosen.get(i))) {
				return false;
			}
		}
		
		return true;
	}
	
	public int latestEnd(ArrayList<Option> schedule) {
		int latest = 0;
		
		for (Option option : schedule) {
			for (TimeBlock block : option.getBlocks()) {
				if (block.getEnd() > latest) {
					latest = block.getEnd();
				}
			}
		}
		
		return latest;
	}
	
	private ArrayList<TimeBlock> blocksOn(ArrayList<Option> schedule, String day) {
	    ArrayList<TimeBlock> result = new ArrayList<>();
	    
	    for (Option option : schedule) { //adds the block to result if it has the same day
	    	for (TimeBlock block : option.getBlocks()) {
	    		if (block.getDay().equals(day)) {
	    			result.add(block);
	    		}
	    	}
	    }
	    
	    return result;
	}

	public int totalGap(ArrayList<Option> schedule) {
	    String[] days = {"Mon", "Tue", "Wed", "Thu", "Fri", "Sat", "Sun"};
	    int total = 0;

	    for (String day : days) {
	        ArrayList<TimeBlock> blocks = blocksOn(schedule, day);
	        blocks.sort((b1, b2) -> b1.getStart() - b2.getStart());

	        for (int i = 0; i < blocks.size() - 1; i++) {
	           int nextBlockStart = blocks.get(i + 1).getStart();
	           int thisBlockEnd = blocks.get(i).getEnd();
	           total += nextBlockStart - thisBlockEnd;
	        }
	    }
	    return total;
	}
	
	public int score(ArrayList<Option> schedule, int gapWeight, int endWeight) {
		int total = 0;
		
		total += totalGap(schedule) * gapWeight;
		total += latestEnd(schedule) * endWeight;
		
		return total;
	}
	
	public static String formatTime(int minutes) {
	    String time = "";
	    
	    int hours = minutes / 60;
	    time += hours + ":";
	    
	    int rMinutes = minutes % 60;
	    
	    if (rMinutes < 10) {
	    	time += "0";
	    }
	    
	    time += rMinutes;
	    
	    return time;
	}
	
	public static int parseTime(String time) {
	    String[] parts = time.split(":"); // "9:05" becomes "9" and "05"
	    int totalMinutes = 0;
	    
	    int hours = Integer.parseInt(parts[0]) * 60;
	    int minutes = Integer.parseInt(parts[1]);
	    
	    totalMinutes += hours + minutes;
	    
	    return totalMinutes;
	}
}
