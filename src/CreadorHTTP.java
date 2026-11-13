public class CreadorHTTP extends CreadorIoT {
    @Override
    public ConectorIoT crearConector() throws Exception{
        return new ConectorHTTP(); //Fábrica especializada en HTTP
    }
}