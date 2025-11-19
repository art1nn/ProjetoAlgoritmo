package modelo;

public class Aresta {
    public int origem;
    public int destino;
    public int peso;

    public Aresta(int origem, int destino, int peso) {
        this.origem = origem;
        this.destino = destino;
        this.peso = peso;
    }

    // Usado pelo Kruskal para ordenar as arestas
    public int getPeso() {
        return peso;
    }

    @Override
    public String toString() {
        return String.format("(%d -> %d, peso: %d)", origem, destino, peso);
    }
}
