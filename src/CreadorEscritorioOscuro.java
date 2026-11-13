public class CreadorEscritorioOscuro extends Creador {
    @Override
    public Componente crearComponente(){
        return new BotonEscritorioOscuro(); //Fábrica especializada en componentes de escritorio oscuro
    }
}