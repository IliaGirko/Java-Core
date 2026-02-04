public class Kogtevran extends Hogwarts {
    private int smart;
    private int wise;
    private int witty;
    private int creativity;

    public Kogtevran(String fullName, int magicalPower, int transgressLimit, int smart, int wise, int witty, int creativity) {
        super(fullName, magicalPower, transgressLimit);
        this.smart = smart;
        this.wise = wise;
        this.witty = witty;
        this.creativity = creativity;
    }

    public static void comparisonOfStudentsOfTheFaculty(Kogtevran first, Kogtevran second) {
        int totalFirst = first.getSmart() + first.getWise() + first.getWitty() + first.getCreativity();
        int totalSecond = second.getSmart() + second.getWise() + second.getWitty() + second.getCreativity();

        System.out.println(
                "У " + first.getFullName() +
                        " Ум = " + first.getSmart() +
                        " баллов, Мудрость = " + first.getWise() +
                        " баллов, Остроумие = " + first.getWitty() +
                        " баллов, Творчество = " + first.getCreativity() + " баллов. У " + second.getFullName() +
                        " Ум = " + second.getSmart() +
                        " баллов, Мудрость = " + second.getWise() +
                        " баллов, Остроумие = " + second.getWitty() +
                        " баллов, Творчество = " + second.getCreativity() + " баллов."
        );
        if (totalFirst > totalSecond) {
            System.out.println("У " + first.getFullName() + " сумма баллов равна " + totalFirst +
                    ", а у " + second.getFullName() + " – " + totalSecond + ". " +
                    "\n" + first.getFullName() + " лучший Когтевранец, чем " + second.getFullName());
        } else if (totalFirst == totalSecond) {
            System.out.println("У " + first.getFullName() + " сумма баллов равна " + totalFirst +
                    ", а у " + second.getFullName() + " – " + totalSecond + ". " +
                    "\n" + first.getFullName() + " и " + second.getFullName() + " имеют одиковое кол-во баллов.");
        } else {
            System.out.println("У " + second.getFullName() + " сумма баллов равна " + totalSecond +
                    ", а у " + first.getFullName() + " – " + totalFirst + ". " +
                    "\n" + second.getFullName() + " лучший Когтевранец, чем " + first.getFullName());
        }
    }

    @Override
    public String toString() {
        return "Студент = " + getFullName() + ", Факультет = Когтевран, " +
                "Сила магии = " + getMagicalPower() +
                " баллов, Расстояние трансгрессии = " + getTransgressLimit() + " км., " +
                "Ум = " + this.smart +
                " баллов, Мудрость = " + this.wise +
                " баллов, Остроумие = " + this.witty +
                " баллов, Творчество = " + this.creativity + " баллов.";
    }

    public int getSmart() {
        return smart;
    }

    public int getWise() {
        return wise;
    }

    public int getWitty() {
        return witty;
    }

    public int getCreativity() {
        return creativity;
    }
}
