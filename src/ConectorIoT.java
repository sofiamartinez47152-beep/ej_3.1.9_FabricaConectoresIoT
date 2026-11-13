public interface ConectorIoT {
    void conectar() throws Exception; //Contrato que puede lanzar excepciones de red
    String obtenerEstado(); //Devuelve métricas del estado operativo
}