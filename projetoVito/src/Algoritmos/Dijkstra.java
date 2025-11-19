package Algoritmos;

import modelo.Grafo;
import modelo.Aresta;
import java.util.*;

public class Dijkstra {

    private static class Par implements Comparable<Par> {
        int v; long dist;
        Par(int v, long dist) { this.v = v; this.dist = dist; }
        public int compareTo(Par o) { return Long.compare(this.dist, o.dist); }
    }

    public long executar(Grafo g, int origem, int destino) {

        Map<Integer, List<Aresta>> adj = g.getAdj();
        int N = g.getNumeroVertices();

        long[] dist = new long[N+1];
        Arrays.fill(dist, Long.MAX_VALUE);
        dist[origem] = 0;

        PriorityQueue<Par> pq = new PriorityQueue<>();
        pq.add(new Par(origem, 0));

        while (!pq.isEmpty()) {
            Par atual = pq.poll();
            if (atual.dist > dist[atual.v]) continue;

            for (Aresta ar : adj.getOrDefault(atual.v, Collections.emptyList())) {
                long nd = dist[atual.v] + ar.peso;
                if (nd < dist[ar.destino]) {
                    dist[ar.destino] = nd;
                    pq.add(new Par(ar.destino, nd));
                }
            }
        }

        return dist[destino];
    }
}