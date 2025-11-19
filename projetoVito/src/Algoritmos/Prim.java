package Algoritmos;

import modelo.Grafo;
import modelo.Aresta;
import java.util.*;

public class Prim {

    public long executar(Grafo g) {
        int N = g.getNumeroVertices();
        Map<Integer, List<Aresta>> adjDir = g.getAdj();

        
        Map<Integer, List<Aresta>> adj = new HashMap<>();
        for (int i = 1; i <= N; i++)
            adj.put(i, new ArrayList<>());

        for (Aresta ar : g.getTodasArestas()) {
            adj.get(ar.origem).add(new Aresta(ar.origem, ar.destino, ar.peso));
            adj.get(ar.destino).add(new Aresta(ar.destino, ar.origem, ar.peso));
        }

        boolean[] vis = new boolean[N+1];
        PriorityQueue<Aresta> pq = new PriorityQueue<>(Comparator.comparingInt(a -> a.peso));

        vis[1] = true;
        pq.addAll(adj.get(1));

        long custo = 0;

        while (!pq.isEmpty()) {
            Aresta ar = pq.poll();
            if (vis[ar.destino]) continue;

            vis[ar.destino] = true;
            custo += ar.peso;

            pq.addAll(adj.get(ar.destino));
        }

        return custo;
    }
}