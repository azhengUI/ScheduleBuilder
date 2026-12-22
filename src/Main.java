public class Main {
    public static void main(String[] args) {
        TimeBlock a = new TimeBlock("Mon", 540, 600); // 9:00-10:00
        TimeBlock b = new TimeBlock("Mon", 570, 630); // 9:30-10:30
        TimeBlock c = new TimeBlock("Mon", 600, 660); // 10:00-11:00
        TimeBlock d = new TimeBlock("Tue", 540, 600); // 9:00-10:00
        TimeBlock e = new TimeBlock("Mon", 480, 720); // 8:00-12:00

        System.out.println(a.overlaps(b)); // true
        System.out.println(b.overlaps(a)); // true
        System.out.println(a.overlaps(c)); // false, back to back is fine
        System.out.println(a.overlaps(d)); // false, different days
        System.out.println(a.overlaps(e)); // true, a is inside e
    }
}