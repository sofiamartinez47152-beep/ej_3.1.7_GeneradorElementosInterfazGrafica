public class CreadorMinimalistaMovil extends Creador {
    @Override
    public Componente crearComponente() {
        return new BotonMinimalistaMovil(); //Fábrica especializada en componentes móviles minimalistas
    }
}