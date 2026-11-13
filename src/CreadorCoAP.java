public class CreadorCoAP extends CreadorIoT {
    @Override
    public ConectorIoT crearConector() throws Exception{
        return new ConectorCoAP(); //Fábrica especializada en CoAP
    }
}