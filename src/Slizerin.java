public class Slizerin extends Hogwarts {
    private int cunning;
    private int determination;
    private int ambition;
    private int resourcefulness;
    private int thirstForPower;

    public Slizerin(String fullName, int magicalPower, int transgressLimit, int cunning, int determination, int ambition, int resourcefulness, int thirstForPower) {
        super(fullName, magicalPower, transgressLimit);
        this.cunning = cunning;
        this.determination = determination;
        this.ambition = ambition;
        this.resourcefulness = resourcefulness;
        this.thirstForPower = thirstForPower;
    }

    public static void comparisonOfStudentsOfTheFaculty(Slizerin first, Slizerin second) {
        int totalFirst = first.getCunning() + first.getDetermination() + first.getAmbition() + first.getResourcefulness() + first.getThirstForPower();
        int totalSecond = second.getCunning() + second.getDetermination() + second.getAmbition() + second.getResourcefulness() + second.getThirstForPower();

        System.out.println(
                "У " + first.getFullName() +
                        " Хитрость = " + first.getCunning() +
                        " баллов, Решительность = " + first.getDetermination() +
                        " баллов, Амбициозность = " + first.getAmbition() +
                        " баллов, Находчивость = " + first.getResourcefulness() +
                        " баллов, Жажда власти = " + first.getThirstForPower() + " баллов. У " + second.getFullName() +
                        " Хитрость = " + second.getCunning() +
                        " баллов, Решительность = " + second.getDetermination() +
                        " баллов, Амбициозность = " + second.getAmbition() +
                        " баллов, Находчивость = " + second.getResourcefulness() +
                        " баллов, Жажда власти = " + second.getThirstForPower() + " баллов."
        );
        if (totalFirst > totalSecond) {
            System.out.println("У " + first.getFullName() + " сумма баллов равна " + totalFirst +
                    ", а у " + second.getFullName() + " – " + totalSecond + ". " +
                    "\n" + first.getFullName() + " лучший Слизеринец, чем " + second.getFullName());
        } else if (totalFirst == totalSecond) {
            System.out.println("У " + first.getFullName() + " сумма баллов равна " + totalFirst +
                    ", а у " + second.getFullName() + " – " + totalSecond + ". " +
                    "\n" + first.getFullName() + " и " + second.getFullName() + " имеют одиковое кол-во баллов.");
        } else {
            System.out.println("У " + second.getFullName() + " сумма баллов равна " + totalSecond +
                    ", а у " + first.getFullName() + " – " + totalFirst + ". " +
                    "\n" + second.getFullName() + " лучший Слизеринец, чем " + first.getFullName());
        }
    }

    @Override
    public String toString() {
        return "Студент = " + getFullName() + ", Факультет = Слизерин, " +
                "Сила магии = " + getMagicalPower() +
                " баллов, Расстояние трансгрессии = " + getTransgressLimit() + " км., " +
                "Хитрость = " + this.cunning +
                " баллов, Решительность = " + this.determination +
                " баллов, Амбициозность = " + this.ambition +
                " баллов, Находчивость = " + this.resourcefulness +
                " баллов, Жажда власти = " + this.thirstForPower + " баллов.";
    }

    public int getCunning() {
        return cunning;
    }

    public int getDetermination() {
        return determination;
    }

    public int getAmbition() {
        return ambition;
    }

    public int getResourcefulness() {
        return resourcefulness;
    }

    public int getThirstForPower() {
        return thirstForPower;
    }
}
