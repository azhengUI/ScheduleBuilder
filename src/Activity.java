import java.util.ArrayList;

public class Activity {
	private String name;
	private ArrayList<Option> options = new ArrayList<>();
	
	public Activity(String name) {
		this.name = name;
	}
	
	public String getName() {
		return this.name;
	}
	public void addOption(Option option) {
		options.add(option);
	}
	
	public ArrayList<Option> getOptions() {
		return this.options;
	}
	

}
