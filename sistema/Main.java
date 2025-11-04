package sistema;

public class Main {
    public static void main(String[] args) {
        Mensajero mensajero = new Mensajero() {
            @Override public void info(String msg) { System.out.println(msg); }   
            @Override public void error(String msg) { System.out.println("ERROR: " + msg); }
        };
        new Sistema(mensajero).iniciarConsola();
    }
}
