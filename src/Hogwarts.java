public class Hogwarts {
    private final String fullName;
    private int magicalPower;
    private int transgressLimit;

    public Hogwarts(String fullName, int magicalPower, int transgressLimit) {
        this.fullName = fullName;
        this.magicalPower = magicalPower;
        this.transgressLimit = transgressLimit;
    }

    public static void comparisonOfStudents(Hogwarts first, Hogwarts second) {
        int totalFirst = first.getMagicalPower() + first.getTransgressLimit();
        int totalSecond = second.getMagicalPower() + second.getTransgressLimit();

        if (totalFirst > totalSecond) {
            System.out.println(first.getFullName() + " обладает бОльшей мощностью магии, чем " + second.getFullName());
        } else if (totalFirst == totalSecond) {
            System.out.println(first.getFullName() + " и " + second.getFullName() + " имеют одинаковую силу магии.");
        } else {
            System.out.println(second.getFullName() + " обладает бОльшей мощностью магии, чем " + first.getFullName());
        }
    }

    public String getFullName() {
        return fullName;
    }

    public int getMagicalPower() {
        return magicalPower;
    }

    public int getTransgressLimit() {
        return transgressLimit;
    }
}
