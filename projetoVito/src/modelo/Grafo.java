package modelo;

import java.io.*;
import java.util.*;
import java.util.zip.GZIPInputStream;

public class Grafo {
    private final Map<Integer, List<Aresta>> adj = new HashMap<>();
    private final List<Aresta> todasArestas = new ArrayList<>();
    private int nVertices = 0;
    private int nArestas = 0;

    public void adicionarAresta(int u, int v, int peso) {
        adj.putIfAbsent(u, new ArrayList<>());
        adj.putIfAbsent(v, new ArrayList<>());
        adj.get(u).add(new Aresta(u, v, peso));
        todasArestas.add(new Aresta(u, v, peso));

        nVertices = Math.max(nVertices, Math.max(u, v));
        nArestas++;
    }

    public void carregarDeArquivo(String caminho) throws IOException {
        BufferedReader br = caminho.endsWith(".gz")
                ? new BufferedReader(new InputStreamReader(new GZIPInputStream(new FileInputStream(caminho))))
                : new BufferedReader(new FileReader(caminho));

        String linha;
        while ((linha = br.readLine()) != null) {

            if (linha.startsWith("c")) continue;

            if (linha.startsWith("p")) {
                String[] p = linha.split(" ");
                nVertices = Integer.parseInt(p[2]);
                nArestas = Integer.parseInt(p[3]);

                for (int i = 1; i <= nVertices; i++)
                    adj.putIfAbsent(i, new ArrayList<>());
            }

            if (linha.startsWith("a")) {
                String[] a = linha.split(" ");
                int u = Integer.parseInt(a[1]);
                int v = Integer.parseInt(a[2]);
                int w = Integer.parseInt(a[3]);
                adicionarAresta(u, v, w);
            }
        }

        br.close();
    }

    public Map<Integer, List<Aresta>> getAdj() {
        return adj;
    }

    public List<Aresta> getTodasArestas() {
        return todasArestas;
    }

    public int getNumeroVertices() {
        return nVertices;
    }

    public int getNumeroArestas() {
        return nArestas;
    }
}