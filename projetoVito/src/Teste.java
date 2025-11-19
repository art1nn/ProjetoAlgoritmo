import java.util.Map;

import Algoritmos.Dijkstra;
import Algoritmos.Kruskal;
import Algoritmos.Prim;
import modelo.Grafo;

public class Teste {
    public static void main(String[] args) {
        Grafo grafo = new Grafo();

        
        grafo.adicionarAresta(1, 2, 2);
        grafo.adicionarAresta(1, 3, 4);
        grafo.adicionarAresta(2, 3, 1);
        grafo.adicionarAresta(2, 4, 7);
        grafo.adicionarAresta(3, 5, 3);
        grafo.adicionarAresta(4, 5, 1);

        System.out.println("== Teste de Algoritmos ==\n");

        // Dijkstra
        long tempoInicioDijkstra = System.currentTimeMillis();
        Dijkstra dijkstra = new Dijkstra();
        long distanciaDestino = dijkstra.executar(grafo, 1, 5);
        long tempoFimDijkstra = System.currentTimeMillis();
        double tempoDijkstraSegundos = (tempoFimDijkstra - tempoInicioDijkstra) / 1000.0;
        
        System.out.println("Dijkstra (1 > 5):");
        System.out.println("  Custo: " + distanciaDestino);
        System.out.println("  Tempo: " + tempoDijkstraSegundos + " s\n");

        // Kruskal
        long tempoInicioKruskal = System.currentTimeMillis();
        Kruskal kruskal = new Kruskal();
        long pesoK = kruskal.executar(grafo);
        long tempoFimKruskal = System.currentTimeMillis();
        double tempoKruskalSegundos = (tempoFimKruskal - tempoInicioKruskal) / 1000.0;
        
        System.out.println("Kruskal (MST):");
        System.out.println("  Custo: " + pesoK);
        System.out.println("  Tempo: " + tempoKruskalSegundos + " s\n");

        // Prim
        long tempoInicioPrim = System.currentTimeMillis();
        Prim prim = new Prim();
        long pesoP = prim.executar(grafo);
        long tempoFimPrim = System.currentTimeMillis();
        double tempoPrimSegundos = (tempoFimPrim - tempoInicioPrim) / 1000.0;
        
        System.out.println("Prim (MST):");
        System.out.println("  Custo: " + pesoP);
        System.out.println("  Tempo: " + tempoPrimSegundos + " s");
    }
}
