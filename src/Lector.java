class Lector extends Thread {
    private Buzon buzon;

    public Lector(Buzon buzon) {
        this.buzon = buzon;
    }

    @Override
    public void run() {
        try {
            buzon.leer();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}