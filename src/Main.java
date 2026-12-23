public class Main {
    public static void main(String[] args) {
        Activity a1 = new Activity("CMSC132");
        Activity a2 = new Activity("MATH141");
        Activity a3 = new Activity("Gym");

        Option a1o1 = new Option("0101");
        a1o1.addBlock(new TimeBlock("Mon", 540, 600)); // 9:00-10:00
        a1o1.addBlock(new TimeBlock("Wed", 540, 600));

        Option a1o2 = new Option("0201");
        a1o2.addBlock(new TimeBlock("Mon", 660, 720)); // 11:00-12:00
        a1o2.addBlock(new TimeBlock("Wed", 660, 720));

        Option a2o1 = new Option("A");
        a2o1.addBlock(new TimeBlock("Mon", 570, 630)); // 9:30-10:30
        a2o1.addBlock(new TimeBlock("Wed", 570, 630));

        Option a2o2 = new Option("B");
        a2o2.addBlock(new TimeBlock("Tue", 540, 600)); // 9:00-10:00
        a2o2.addBlock(new TimeBlock("Thu", 540, 600));

        Option a3o1 = new Option("Morning");
        a3o1.addBlock(new TimeBlock("Tue", 570, 630)); // 9:30-10:30

        Option a3o2 = new Option("Midday");
        a3o2.addBlock(new TimeBlock("Wed", 690, 750)); // 11:30-12:30

        a1.addOption(a1o1);
        a1.addOption(a1o2);
        a2.addOption(a2o1);
        a2.addOption(a2o2);
        a3.addOption(a3o1);
        a3.addOption(a3o2);

        for (Option x : a1.getOptions()) {
            for (Option y : a2.getOptions()) {
                for (Option z : a3.getOptions()) {
                    if (!x.conflictsWith(y) && !x.conflictsWith(z) && !y.conflictsWith(z)) { // your turn: 2 more pairs
                        System.out.println(x.getName() + ", " + y.getName() + ", " + z.getName());
                    }
                }
            }
        }
    }
}