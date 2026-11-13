public class CreadorMQTT extends CreadorIoT {
    @Override
    public ConectorIoT crearConector() throws Exception{
        return new ConectorMQTT(); //Fábrica especializada en MQTT
    }
}