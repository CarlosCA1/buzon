class Escritor extends Thread {
    private Buzon buzon;
    private String mensaje;

    public Escritor(Buzon buzon, String mensaje) {
        this.buzon = buzon;
        this.mensaje = mensaje;
    }

    @Override
    public void run() {
        try {
            buzon.escribir(mensaje);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}