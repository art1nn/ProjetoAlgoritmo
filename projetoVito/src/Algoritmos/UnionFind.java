package Algoritmos;

public class UnionFind {
    private final int[] pai, rank;

    public UnionFind(int n) {
        pai = new int[n+1];
        rank = new int[n+1];
        for (int i = 1; i <= n; i++) pai[i] = i;
    }

    public int find(int x) {
        if (pai[x] != x) pai[x] = find(pai[x]);
        return pai[x];
    }

    public boolean union(int a, int b) {
        a = find(a); b = find(b);
        if (a == b) return false;
        if (rank[a] < rank[b]) pai[a] = b;
        else if (rank[b] < rank[a]) pai[b] = a;
        else { pai[b] = a; rank[a]++; }
        return true;
    }
}