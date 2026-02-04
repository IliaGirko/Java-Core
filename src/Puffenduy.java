public class Puffenduy extends Hogwarts {
    private int hardworking;
    private int loyal;
    private int honest;

    public Puffenduy(String fullName, int magicalPower, int transgressLimit, int hardworking, int loyal, int honest) {
        super(fullName, magicalPower, transgressLimit);
        this.hardworking = hardworking;
        this.loyal = loyal;
        this.honest = honest;
    }

    public static void comparisonOfStudentsOfTheFaculty(Puffenduy first, Puffenduy second) {
        int totalFirst = first.getHardworking() + first.getLoyal() + first.getHonest();
        int totalSecond = second.getHardworking() + second.getLoyal() + second.getHonest();

        System.out.println(
                "У " + first.getFullName() +
                        " Трудолюбие = " + first.getHardworking() +
                        " баллов, Верность = " + first.getLoyal() +
                        " баллов, Честность = " + first.getHonest() + " баллов. У " + second.getFullName() +
                        " Трудолюбие = " + second.getHardworking() +
                        " баллов, Верность = " + second.getLoyal() +
                        " баллов, Честность = " + second.getHonest() + " баллов."
        );
        if (totalFirst > totalSecond) {
            System.out.println("У " + first.getFullName() + " сумма баллов равна " + totalFirst +
                    ", а у " + second.getFullName() + " – " + totalSecond + ". " +
                    "\n" + first.getFullName() + " лучший Пуффендуец, чем " + second.getFullName());
        } else if (totalFirst == totalSecond) {
            System.out.println("У " + first.getFullName() + " сумма баллов равна " + totalFirst +
                    ", а у " + second.getFullName() + " – " + totalSecond + ". " +
                    "\n" + first.getFullName() + " и " + second.getFullName() + " имеют одиковое кол-во баллов.");
        } else {
            System.out.println("У " + second.getFullName() + " сумма баллов равна " + totalSecond +
                    ", а у " + first.getFullName() + " – " + totalFirst + ". " +
                    "\n" + second.getFullName() + " лучший Пуффендуец, чем " + first.getFullName());
        }
    }

    @Override
    public String toString() {
        return "Студент = " + getFullName() + ", Факультет = Пуффендуй, " +
                "Сила магии = " + getMagicalPower() +
                " баллов, Расстояние трансгрессии = " + getTransgressLimit() + " км., " +
                "Трудолюбие = " + this.hardworking +
                " баллов, Верность = " + this.loyal +
                " баллов, Честность = " + this.honest + " баллов.";
    }

    public int getHardworking() {
        return hardworking;
    }

    public int getLoyal() {
        return loyal;
    }

    public int getHonest() {
        return honest;
    }
}
