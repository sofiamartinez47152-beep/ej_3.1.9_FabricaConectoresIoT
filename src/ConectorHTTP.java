public class ConectorHTTP implements ConectorIoT {
    private String estado = "Desconectado";
    @Override
    public void conectar() throws Exception{
        System.out.println("Validando token API y abriendo socket HTTP REST...");
        this.estado = "Conectado vía HTTP REST";
    }
    @Override
    public String obtenerEstado(){
        return estado;
    }
}