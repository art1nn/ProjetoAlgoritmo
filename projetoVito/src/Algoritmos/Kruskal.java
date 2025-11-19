package Algoritmos;

import modelo.Grafo;
import modelo.Aresta;
import java.util.*;

public class Kruskal {

    public long executar(Grafo g) {
        List<Aresta> lista = g.getTodasArestas();
        lista.sort(Comparator.comparingInt(a -> a.peso));

        UnionFind uf = new UnionFind(g.getNumeroVertices());
        long custo = 0;

        for (Aresta ar : lista) {
            if (uf.union(ar.origem, ar.destino))
                custo += ar.peso;
        }

        return custo;
    }
}