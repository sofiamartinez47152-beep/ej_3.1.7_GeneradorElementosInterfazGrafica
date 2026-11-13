public abstract class Creador{
    public abstract Componente crearComponente(); //Metodo fábrica: Las subclases definen la estética
    public void construirInterfaz(){
        Componente componente = crearComponente(); //Pide el componente compatible a la fábrica
        System.out.println("Verificando compatibilidad de estilo y paleta visual...");
        componente.renderizar(); //Renderiza respetando el contrato gráfico
        componente.manejarEvento(); //Simula la interacción del usuario
    }
}