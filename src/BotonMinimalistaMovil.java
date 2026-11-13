public class BotonMinimalistaMovil implements Componente{
    @Override
    public void renderizar(){
        System.out.println("Renderizando Botón: Estilo Móvil Minimalista (Bordes redondeados, sombra suave).");
    }
    @Override
    public void manejarEvento(){
        System.out.println("Evento: Toque táctil registrado en el botón minimalista.");
    }
}