import Algoritmos.*;
import modelo.Grafo;

public class Main {

    public static void main(String[] args) throws Exception {

        String[] arquivos = {
            "USA-road-d.NY.gr.gz",
            "USA-road-d.BAY.gr.gz",
            "USA-road-d.COL.gr.gz"
        };

        System.out.println("----------------------------------------------------------------------------------------");
        System.out.println("| Grafo         |    n    |     m    |   CM (Dijkstra)    |    Kruskal    |     Prim    |");
        System.out.println("|               |         |          |  Custo   Tempo (s)  | Custo Tempo   | Custo Tempo |");
        System.out.println("----------------------------------------------------------------------------------------");

        for (String nome : arquivos) {

            Grafo g = new Grafo();
            g.carregarDeArquivo("datasets/" + nome);

            Dijkstra dij = new Dijkstra();
            Prim prim = new Prim();
            Kruskal kru = new Kruskal();

            long t1 = System.nanoTime();
            long custoDij = dij.executar(g, 1, g.getNumeroVertices());
            long t2 = System.nanoTime();

            double tempoDij = (t2 - t1) / 1e9;

            t1 = System.nanoTime();
            long custoKru = kru.executar(g);
            t2 = System.nanoTime();

            double tempoKru = (t2 - t1) / 1e9;

            t1 = System.nanoTime();
            long custoPrim = prim.executar(g);
            t2 = System.nanoTime();

            double tempoPrim = (t2 - t1) / 1e9;

            System.out.printf("| %-13s | %7d | %8d | %8d  %8.3f | %10d %6.3f | %10d %6.3f |\n",
                    nome,
                    g.getNumeroVertices(),
                    g.getNumeroArestas(),
                    custoDij, tempoDij,
                    custoKru, tempoKru,
                    custoPrim, tempoPrim
            );
        }

        System.out.println("----------------------------------------------------------------------------------------");
    }
}