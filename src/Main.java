public class Main {
    public static void main(String[] args) {
        System.out.println("Inicializando Interfaz con Estilo Escritorio Oscuro...");
        Creador interfazEscritorio = new CreadorEscritorioOscuro(); //Usa la fábrica de escritorio
        interfazEscritorio.construirInterfaz();

        System.out.println("\nInicializando Interfaz con Estilo Móvil Minimalista...");
        Creador interfazMobil = new CreadorMinimalistaMovil(); //Usa la fábrica móvil
        interfazMobil.construirInterfaz();
    }
}