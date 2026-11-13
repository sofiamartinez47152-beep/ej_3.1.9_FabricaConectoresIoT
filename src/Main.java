public class Main {
    public static void main(String[] args){
        System.out.println("Probando Conector MQTT:");
        CreadorIoT gestorMQTT = new CreadorMQTT();
        gestorMQTT.inicializarCanal();

        System.out.println("\nProbando Conector HTTP:");
        CreadorIoT gestorHTTP = new CreadorHTTP();
        gestorHTTP.inicializarCanal();

        System.out.println("\nProbando Conector CoAP:");
        CreadorIoT gestorCoAP = new CreadorCoAP();
        gestorCoAP.inicializarCanal();
    }
}