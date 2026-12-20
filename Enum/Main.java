public class Main {

    public static void main(String[] args) {

        Triangolo triangolo = new Triangolo(8, 4);

        Rettangolo rettangolo = new Rettangolo(8, 4);

        System.out.println("Tipo: " + triangolo.tipo);
        triangolo.calcolaArea();

        System.out.println("Tipo: " + rettangolo.tipo);
        rettangolo.calcolaArea();

    }
}
