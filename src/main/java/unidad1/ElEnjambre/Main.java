package unidad1.ElEnjambre;

public class Main {

    public static void main(String[] args) {

        AgenteInteligente agente1 = new Explorador();
        AgenteInteligente agente2 = new Recolector();
        AgenteInteligente agente3 = new Defensor();

        agente1.tomarDecision();
        agente2.tomarDecision();
        agente3.tomarDecision();

    }
}
