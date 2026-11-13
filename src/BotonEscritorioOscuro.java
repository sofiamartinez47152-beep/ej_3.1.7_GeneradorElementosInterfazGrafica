public class BotonEscritorioOscuro implements Componente {
    @Override
    public void renderizar(){
        System.out.println("Renderizando Botón: Estilo Escritorio Oscuro (Bordes rectos, fondo gris oscuro).");
    }
    @Override
    public void manejarEvento(){
        System.out.println("Evento: Clic de escritorio registrado en el botón oscuro.");
    }
}