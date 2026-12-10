class UnionFind {
    int[] parent;

    public UnionFind(int n){
        parent = new int[n+1];
        for(int i=0; i<n; ++i){
            parent[i] = i;
        }
    }

    public int find(int x){
        if(parent[x] == x){
            return x;
        }

        return find(parent[x]);
    }

    public boolean union(int x, int y){
        int p1 = find(x);
        int p2 = find(y);

        if(p1 == p2){
            return false;
        }

        parent[p2] = p1;
        return true;
    }
}

class Solution {
    public int[] findRedundantConnection(int[][] edges) {
        int n = edges.length;
        UnionFind uf = new UnionFind(n);
        int ans = -1;

        for(int i=0; i<n; ++i){
            if(!uf.union(edges[i][0], edges[i][1])){
                ans = i;
            }
        }

        return edges[ans];
    }
}
