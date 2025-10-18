class Buzon {
    private String mensaje;
    private boolean lleno = false;

    public synchronized void escribir(String msg) throws InterruptedException {
        while (lleno) {
            wait();
        }
        mensaje = msg;
        lleno = true;
        System.out.println("Escritor escribió: " + msg);
        notifyAll();
    }

    public synchronized String leer() throws InterruptedException {
        while (!lleno) {
            wait();
        }
        String msgLeido = mensaje;
        mensaje = null;
        lleno = false;
        System.out.println("Lector leyó: " + msgLeido);
        notifyAll();
        return msgLeido;
    }
}