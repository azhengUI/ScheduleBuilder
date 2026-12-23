import java.util.ArrayList;

public class Option {
	public String name;
	private ArrayList<TimeBlock> blocks = new ArrayList<>();
	
	public Option(String name) {
		this.name = name;
	}
	
	public String getName() {
		return this.name;
	}
	
	public void addBlock(TimeBlock block) {
		blocks.add(block);
	}
	
	public ArrayList<TimeBlock> getBlocks() {
		return this.blocks;
	}
	
	public boolean conflictsWith(Option other) {
		
		/*loops through blocks and compares each block with each block 
		 * with the other blocks
		 */
		for (int i = 0; i < this.blocks.size(); i++) {
			for (int j = 0; j < other.blocks.size(); j++) {
				if (this.blocks.get(i).overlaps(other.blocks.get(j) )) {
					return true;
				}
			}
		}
		
		return false;
	}
}
