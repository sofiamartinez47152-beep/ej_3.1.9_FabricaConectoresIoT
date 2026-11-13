public class ConectorCoAP implements ConectorIoT {
    private String estado = "Desconectado";
    @Override
    public void conectar() throws Exception{
        System.out.println("Configurando canal UDP de baja potencia CoAP...");
        this.estado = "Conectado vía CoAP (UDP)";
    }
    @Override
    public String obtenerEstado(){
        return estado;
    }
}