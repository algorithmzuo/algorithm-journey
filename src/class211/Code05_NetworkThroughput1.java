package class211;

// 网络吞吐量，java版
// 一共有k个路由器，m条双向链路，给定每条链路的两个端点和长度
// 给定每个路由器的吞吐量，表示每秒最多能转发多少个数据包
// 起点是1号路由器，终点是k号路由器，两者的吞吐量均无限制，也没有直接链路
// 链路的带宽无限制，数据包只能沿最短路径转发，可以走不同的最短路径
// 求每秒最多能从1号路由器向k号路由器发送多少个数据包
// 1 <= k <= 500
// 1 <= m <= 100000
// 1 <= 链路长度、路由器吞吐量 <= 10^9
// 测试链接 : https://www.luogu.com.cn/problem/P3171
// 提交以下的code，提交时请把类名改成"Main"，可以通过所有测试用例

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.util.PriorityQueue;

public class Code05_NetworkThroughput1 {

	public static int MAXK = 501;
	public static int MAXN = 1001;
	public static int MAXM = 200001;
	public static long INF = 1L << 60;
	public static int n;

	// 路由器数量最多500，原图使用邻接矩阵建图即可
	public static long[][] graph = new long[MAXK][MAXK];

	// dijkstra算法
	public static PriorityQueue<long[]> heap = new PriorityQueue<>((a, b) -> Long.compare(a[0], b[0]));
	public static long[] dist = new long[MAXN];
	public static boolean[] vis = new boolean[MAXN];

	// 网络流建图
	public static int[] head = new int[MAXN];
	public static int[] nxt = new int[MAXM << 1];
	public static int[] to = new int[MAXM << 1];
	public static long[] limit = new long[MAXM << 1];
	public static int cntg;

	// 最大流
	public static int[] dis = new int[MAXN];
	public static int[] que = new int[MAXN];
	public static int[] cur = new int[MAXN];

	public static void addEdge(int u, int v, long w) {
		nxt[++cntg] = head[u];
		to[cntg] = v;
		limit[cntg] = w;
		head[u] = cntg;
	}

	public static void bfs(int s) {
		for (int i = 1; i <= n; i++) {
			dis[i] = n;
			cur[i] = head[i];
		}
		dis[s] = 0;
		int l = 1, r = 0;
		que[++r] = s;
		while (l <= r) {
			int u = que[l++];
			for (int e = head[u]; e > 0; e = nxt[e]) {
				int v = to[e];
				long lim = limit[e];
				if (dis[v] == n && lim > 0) {
					dis[v] = dis[u] + 1;
					que[++r] = v;
				}
			}
		}
	}

	public static long dfs(int u, long rest, int t) {
		if (u == t) {
			return rest;
		}
		long flow = 0;
		for (int e = cur[u]; e > 0 && rest > 0; e = nxt[e]) {
			cur[u] = e;
			int v = to[e];
			long lim = limit[e];
			if (dis[u] + 1 == dis[v] && lim > 0) {
				long k = dfs(v, Math.min(rest, lim), t);
				flow += k;
				rest -= k;
				limit[e] -= k;
				limit[e ^ 1] += k;
			}
		}
		return flow;
	}

	public static long maxflow(int s, int t) {
		long flow = 0;
		bfs(s);
		while (dis[t] != n) {
			flow += dfs(s, INF, t);
			bfs(s);
		}
		return flow;
	}

	public static void dijkstra(int s, int k) {
		for (int i = 1; i <= k; i++) {
			dist[i] = INF;
			vis[i] = false;
		}
		dist[s] = 0;
		heap.clear();
		heap.add(new long[] { 0, s });
		while (!heap.isEmpty()) {
			long[] cur = heap.poll();
			long d = cur[0];
			int u = (int) cur[1];
			if (!vis[u]) {
				vis[u] = true;
				for (int v = 1; v <= k; v++) {
					if (graph[u][v] != INF && !vis[v] && dist[v] > d + graph[u][v]) {
						dist[v] = d + graph[u][v];
						heap.add(new long[] { dist[v], v });
					}
				}
			}
		}
	}

	public static void main(String[] args) throws Exception {
		FastReader in = new FastReader(System.in);
		PrintWriter out = new PrintWriter(new OutputStreamWriter(System.out));
		int k = in.nextInt();
		int m = in.nextInt();
		for (int i = 1; i <= k; i++) {
			for (int j = 1; j <= k; j++) {
				graph[i][j] = INF;
			}
		}
		// 如果u和v之间有多条直接链路，只保留长度最短的一条
		for (int i = 1, u, v, d; i <= m; i++) {
			u = in.nextInt();
			v = in.nextInt();
			d = in.nextInt();
			if (d < graph[u][v]) {
				graph[u][v] = d;
				graph[v][u] = d;
			}
		}
		// 求1号路由器到各个路由器的最短距离
		dijkstra(1, k);
		// i号路由器的入点为i，出点为k + i
		n = k << 1;
		int s = 1;
		int t = n;
		cntg = 1;
		for (int i = 1, w; i <= k; i++) {
			w = in.nextInt();
			if (i == 1 || i == k) {
				addEdge(i, k + i, INF);
				addEdge(k + i, i, 0);
			} else {
				addEdge(i, k + i, w);
				addEdge(k + i, i, 0);
			}
		}
		for (int u = 1; u <= k; u++) {
			if (dist[u] != INF) {
				for (int v = 1; v <= k; v++) {
					// 如果u到v是最短路的边，那么u的出点连向v的入点
					if (graph[u][v] != INF && dist[u] + graph[u][v] == dist[v]) {
						addEdge(k + u, v, INF);
						addEdge(v, k + u, 0);
					}
				}
			}
		}
		out.println(maxflow(s, t));
		out.flush();
		out.close();
	}

	// 读写工具类
	static class FastReader {

		private final byte[] buffer = new byte[1 << 16];
		private int ptr = 0, len = 0;
		private final InputStream in;

		FastReader(InputStream in) {
			this.in = in;
		}

		private int readByte() throws IOException {
			if (ptr >= len) {
				len = in.read(buffer);
				ptr = 0;
				if (len <= 0)
					return -1;
			}
			return buffer[ptr++];
		}

		int nextInt() throws IOException {
			int c;
			do {
				c = readByte();
			} while (c <= ' ' && c != -1);
			boolean neg = false;
			if (c == '-') {
				neg = true;
				c = readByte();
			}
			int val = 0;
			while (c > ' ' && c != -1) {
				val = val * 10 + (c - '0');
				c = readByte();
			}
			return neg ? -val : val;
		}

	}

}