public class Gryffindor extends Hogwarts {
    private int nobility;
    private int honor;
    private int courage;

    public Gryffindor(String fullName, int magicalPower, int transgressLimit, int nobility, int honor, int courage) {
        super(fullName, magicalPower, transgressLimit);
        this.nobility = nobility;
        this.honor = honor;
        this.courage = courage;
    }

    public static void comparisonOfStudentsOfTheFaculty(Gryffindor first, Gryffindor second) {
        int totalFirst = first.getNobility() + first.getHonor() + first.getCourage();
        int totalSecond = second.getNobility() + second.getHonor() + second.getCourage();

        System.out.println(
                "У " + first.getFullName() +
                        " Благородство = " + first.getNobility() +
                        " баллов, Честь = " + first.getHonor() +
                        " баллов, Храбрость = " + first.getCourage() + " баллов. У " + second.getFullName() +
                        " Благородство = " + second.getNobility() +
                        " баллов, Честь = " + second.getHonor() +
                        " баллов, Храбрость = " + second.getCourage() + " баллов."
        );
        if (totalFirst > totalSecond) {
            System.out.println("У " + first.getFullName() + " сумма баллов равна " + totalFirst +
                    ", а у " + second.getFullName() + " – " + totalSecond + ". " +
                    "\n" + first.getFullName() + " лучший Гриффиндорец, чем " + second.getFullName());
        } else if (totalFirst == totalSecond) {
            System.out.println("У " + first.getFullName() + " сумма баллов равна " + totalFirst +
                    ", а у " + second.getFullName() + " – " + totalSecond + ". " +
                    "\n" + first.getFullName() + " и " + second.getFullName() + " имеют одиковое кол-во баллов.");
        } else {
            System.out.println("У " + second.getFullName() + " сумма баллов равна " + totalSecond +
                    ", а у " + first.getFullName() + " – " + totalFirst + ". " +
                    "\n" + second.getFullName() + " лучший Гриффиндорец, чем " + first.getFullName());
        }
    }

    @Override
    public String toString() {
        return "Студент = " + getFullName() + ", Факультет = Гриффиндор, " +
                "Сила магии = " + getMagicalPower() +
                " баллов, Расстояние трансгрессии = " + getTransgressLimit() + " км., " +
                "Благородство = " + this.nobility +
                " баллов, Честь = " + this.honor +
                " баллов, Храбрость = " + this.courage + " баллов.";
    }

    public int getNobility() {
        return nobility;
    }

    public int getHonor() {
        return honor;
    }

    public int getCourage() {
        return courage;
    }
}
