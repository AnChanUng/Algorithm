import java.util.*;
import java.io.*;
/*
    n개의 집, m개의 길
    길을 유지하는데 유지비
    두집사이 경로 항상존재

    마을 안에 집들이 서로 연결되도록 분할
    -> 유지비가 최소가 되게하면서 모든 정점 지나기

    집의개수: n, 길의개수: m

    알고리즘: 다익스트라

    1. dijkstra()
    
*/
public class Main {
    static List<Node>[] graph;
    static boolean[] vis;
    static int n, m;

    static class Node implements Comparable<Node> {
        int to, cost;

        Node(int to, int cost) {
            this.to = to;
            this.cost = cost;
        }

        public int compareTo(Node o) {
            return Integer.compare(this.cost, o.cost);
        }
    }
    
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;

        st = new StringTokenizer(br.readLine());

        n = Integer.parseInt(st.nextToken());
        m = Integer.parseInt(st.nextToken());
        
        vis = new boolean[n+1];
        graph = new List[n+1];
        for(int i=1; i<=n; i++) {
            graph[i] = new ArrayList<>();
        }
        
        for(int i=0; i<m; i++) {
            st = new StringTokenizer(br.readLine());
            int a = Integer.parseInt(st.nextToken());
            int b = Integer.parseInt(st.nextToken());
            int c = Integer.parseInt(st.nextToken());
            graph[a].add(new Node(b, c));
            graph[b].add(new Node(a, c));
        }

        prim(1);
    }

    private static void prim(int start) {
    PriorityQueue<Node> pq = new PriorityQueue<>();
    pq.offer(new Node(start, 0));

    int sum = 0;     
    int maxEdge = 0; 
    int cnt = 0;    
    while (!pq.isEmpty()) {
        Node cur = pq.poll();
        if (vis[cur.to]) continue;
        vis[cur.to] = true;

        sum += cur.cost;
        maxEdge = Math.max(maxEdge, cur.cost);
        if (++cnt == n) break;
        
        for (Node next : graph[cur.to]) {
            if (!vis[next.to]) {
                pq.offer(new Node(next.to, next.cost));
            }
        }
    }

    System.out.println(sum - maxEdge);
    }
}