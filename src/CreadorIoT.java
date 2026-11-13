public abstract class CreadorIoT {
    public abstract ConectorIoT crearConector() throws Exception; //Metodo fábrica
    //Lógica central con manejo de excepciones robusto ante fallos de red
    public void inicializarCanal(){
        try{
            System.out.println("Iniciando secuencia de telemetría industrial...");
            ConectorIoT conector = crearConector(); //Pide el objeto a la fábrica
            conector.conectar(); //Intenta conectar aplicando reglas de red
            System.out.println("Métrica inicial registrada: " + conector.obtenerEstado());
        }catch (Exception e){
            System.out.println("Error crítico en la inicialización del protocolo: " + e.getMessage());
        }
    }
}