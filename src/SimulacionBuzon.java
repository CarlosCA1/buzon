public class SimulacionBuzon {
    public static void main(String[] args) {
        Buzon buzon = new Buzon();

        Escritor escritor1 = new Escritor(buzon, "Hola. ¿Qué tal?");
        Escritor escritor2 = new Escritor(buzon, "Muy buenas");

        Lector lector1 = new Lector(buzon);
        Lector lector2 = new Lector(buzon);

        lector1.start();
        escritor1.start();
        escritor2.start();
        lector2.start();
    }
}