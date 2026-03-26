package unidad1.agenteIA;

public class AiAgent {
    protected int energia;

    public AiAgent(int energia) {
        this.energia = energia;
    }

    public void moverse() {
        System.out.println("El agente se está moviendo");
    }
}
