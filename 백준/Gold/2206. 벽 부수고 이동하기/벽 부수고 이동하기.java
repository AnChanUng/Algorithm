import java.util.*;
import java.io.*;
/*
    (1, 1) -> (N, M) 최단 경로 이동
    벽을 한개까지 부수고 이동 가능

    알고리즘: bfs
    Q(x, y, 벽을 부순 횟수, 이동 거리)

    벽을 부수는 기준을 어떻게 선택할 것인가?
    - 걍 벽이 보이면 부순다.
    - 최대한 이동하다가 이동못할때 부순다
    -> 근데 만약 초반에 벽을 뚫고 가야 빨리 갈 수 있다면?

    bfs(0, 0)
*/
public class Main {
    static final int[] dx = {0, 1, 0, -1};
    static final int[] dy = {1, 0, -1, 0};
    static int[][] board;
    static boolean[][][] vis;
    static int n, m;
    
    static class Node {
        int x;
        int y;
        int cnt; // 부순횟수
        int dist; // 이동거리

        Node(int x, int y, int cnt, int dist) {
            this.x = x;
            this.y = y;
            this.cnt = cnt;
            this.dist = dist;
        }
    }
    
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;

        st = new StringTokenizer(br.readLine());
        n = Integer.parseInt(st.nextToken());
        m = Integer.parseInt(st.nextToken());

        vis = new boolean[n][m][2];
        board = new int[n][m];
        for(int i=0; i<n; i++) {
            String str = br.readLine();
            for(int j=0; j<m; j++) {
                board[i][j] = str.charAt(j) - '0';
            }
        }
      
        System.out.print(bfs(0, 0));
    }
    
    private static int bfs(int x, int y) {
        Queue<Node> q = new ArrayDeque<>();
        q.offer(new Node(x, y, 0, 1));
        vis[x][y][0] = true;
        while(!q.isEmpty()) {
            Node cur = q.poll();

            if(cur.x == n-1 && cur.y == m-1) {
                return cur.dist;
            }
            
            for(int dir=0; dir<4; dir++) {
                int nx = cur.x + dx[dir];
                int ny = cur.y + dy[dir];
                if(nx < 0 || nx >= n || ny < 0 || ny >= m) continue;

                int dist = cur.dist + 1;       
                
                if(board[nx][ny] == 0) {
                    if(vis[nx][ny][cur.cnt]) continue;
                    q.offer(new Node(nx, ny, cur.cnt, dist));
                    vis[nx][ny][cur.cnt] = true;
                }
                
                // 이동할 공간이 없고 cnt가 0이면 벽부수기
                if(board[nx][ny] == 1 && cur.cnt == 0) {
                    if(vis[nx][ny][1]) continue;
                    q.offer(new Node(nx, ny, 1, dist));
                    vis[nx][ny][cur.cnt] = true;
                }
                
            }
        }
        return -1;
    }
}