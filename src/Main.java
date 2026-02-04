public class Main {
    public static void main(String[] args) {
        Gryffindor garryPotter = new Gryffindor("Гарри Поттер", 100, 100, 10, 20, 30);
        Gryffindor germionaGreinger = new Gryffindor("Гермиона Грейнджер", 10, 20, 100, 100, 30);
        Gryffindor ronUizli = new Gryffindor("Рон Уизли", 40, 30, 40, 50, 60);

        Slizerin drakoMalfoy = new Slizerin("Драко Малфой", 100, 50, 30, 100, 20, 100, 100);
        Slizerin grahamMontegu = new Slizerin("Грэхэм Монтегю", 10, 50, 30, 10, 20, 100, 100);
        Slizerin gregotyGoyl = new Slizerin("Грегори Гойл", 90, 100, 50, 50, 100, 20, 100);

        Puffenduy zaharyaSmith = new Puffenduy("Захария Смит", 40, 50, 100, 100, 100);
        Puffenduy sedrikDiggory = new Puffenduy("Седрик Диггори", 6, 6, 20, 100, 100);
        Puffenduy djastinFinchFletchy = new Puffenduy("Джастин Финч-Флетчли", 60, 60, 20, 100, 100);

        Kogtevran chouChang = new Kogtevran("Чжоу Чанг", 1, 100, 1, 1, 1, 100);
        Kogtevran padmaPatil = new Kogtevran("Падма Патил", 10, 100, 10, 10, 10, 100);
        Kogtevran markusBelby = new Kogtevran("Маркус Белби", 100, 10, 100, 100, 100, 10);

        System.out.println(garryPotter);
        System.out.println();
        System.out.println(drakoMalfoy);
        System.out.println();
        System.out.println(zaharyaSmith);
        System.out.println();
        System.out.println(chouChang);

        System.out.println();
        Gryffindor.comparisonOfStudentsOfTheFaculty(germionaGreinger, ronUizli);
        System.out.println();
        Gryffindor.comparisonOfStudentsOfTheFaculty(ronUizli, germionaGreinger);
        System.out.println();
        Slizerin.comparisonOfStudentsOfTheFaculty(grahamMontegu, gregotyGoyl);
        System.out.println();
        Puffenduy.comparisonOfStudentsOfTheFaculty(sedrikDiggory, djastinFinchFletchy);
        System.out.println();
        Kogtevran.comparisonOfStudentsOfTheFaculty(padmaPatil, markusBelby);

        System.out.println();
        Hogwarts.comparisonOfStudents(germionaGreinger, ronUizli);
        System.out.println();
        Hogwarts.comparisonOfStudents(padmaPatil, djastinFinchFletchy);
    }
}
