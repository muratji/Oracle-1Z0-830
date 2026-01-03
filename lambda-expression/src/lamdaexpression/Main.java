package lamdaexpression;

public class Main {
    public static void main(String[] args) {

       // Anonymous
        Animals animal = new Animals() {
            @Override
            public void show(String name, int speed) {
                System.out.println("Un " + name + " peut atteindre la vitesse de " + speed + " km par heure");
            }
        };
        animal.show("Tigre", 80);

        // Lambda expression
        Animals animal2 = (n, s) ->
            System.out.println("Un " + n + " peut atteindre la vitesse de " + s + " km par heure");
        Animals animal3 = display();
        Animals animal4 = Main::display2;


        animal2.show("Gepard", 100);
        animal3.show("Gepard", 100);
        animal4.show("Gepard", 100);
    }

    private static void display2(String n, int s) {
        System.out.println("Un " + n + " peut atteindre la vitesse de " + s + " km par heure");
    }

    private static Animals display() {
        return (n, s) ->
                System.out.println("Un " + n + " peut atteindre la vitesse de " + s + " km par heure");
    }

}