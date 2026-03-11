package unidad1.agenteIA;


public class ExplorerDrone extends AiAgent{
    protected int energia;

    @Override
    public AiAgent(int energia) {
        this.energia = energia;
    }
}
