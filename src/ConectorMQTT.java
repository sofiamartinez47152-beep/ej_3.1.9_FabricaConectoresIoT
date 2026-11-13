public class ConectorMQTT implements ConectorIoT {
    private String estado = "Desconectado";
    @Override
    public void conectar() throws Exception{
        System.out.println("Validando credenciales TLS y conectando al broker MQTT...");
        //Simulación de validación
        this.estado = "Conectado vía MQTT (QoS 1)";
    }
    @Override
    public String obtenerEstado() {
        return estado;
    }
}