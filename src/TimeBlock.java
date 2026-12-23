
public class TimeBlock {
	private String day;
	private int start; // minutes since midnight
	private int end;
	
	public TimeBlock(String day, int start, int end) {
		this.day = day;
		this.start = start;
		this.end = end;
	}		
	
	public boolean overlaps(TimeBlock other) {
		
		if (this.day.equals(other.day)) {
			if (this.start < other.end && other.start < this.end) {
				return true;
			}
		}
		
		return false;
	}
	
	public String getDay() {
		return this.day;
	}
	
	public int getStart() {
		return this.start;
	}
	
	public int getEnd() {
		return this.end;
	}
}
