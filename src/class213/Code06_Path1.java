package class213;

// 路径，java版
// 一共n个点，m条有向边，可能有重边，给定每条边的起点、终点和长度w
// 封锁一条边的代价为这条边的长度，封锁后不能再经过这条边
// 希望封锁若干条边，使1号点到n号点的最短路变长，或者无法到达
// 打印最小的封锁总代价，如果一开始1号点就无法到达n号点，打印0
// 第一行给定测试数据组数t，每组数据先给定n和m，然后给定m条边
// 1 <= t <= 10
// 1 <= n, m <= 10^4
// 1 <= w <= 10^9
// 测试链接 : https://acm.hdu.edu.cn/showproblem.php?pid=6582
// 提交以下的code，提交时请把类名改成"Main"，可以通过所有测试用例

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.util.PriorityQueue;

public class Code06_Path1 {

	public static int MAXN = 10001;
	public static int MAXM = 10001;
	public static long INF = 1L << 60;
	public static int n, m;

	public static int[] head = new int[MAXN];
	public static int[] nxt = new int[MAXM << 1];
	public static int[] to = new int[MAXM << 1];
	public static long[] limit = new long[MAXM << 1];
	public static int cntg;

	public static int[] dis = new int[MAXN];
	public static int[] que = new int[MAXN];
	public static int[] cur = new int[MAXN];

	// dijkstra算法
	public static PriorityQueue<long[]> heap = new PriorityQueue<>((a, b) -> Long.compare(a[0], b[0]));
	public static long[] dist = new long[MAXN];
	public static boolean[] vis = new boolean[MAXN];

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

	public static void dijkstra(int s) {
		for (int i = 1; i <= n; i++) {
			dist[i] = INF;
			vis[i] = false;
		}
		dist[s] = 0;
		heap.clear();
		heap.add(new long[] { 0, s });
		while (!heap.isEmpty()) {
			long[] c = heap.poll();
			long d = c[0];
			int u = (int) c[1];
			if (!vis[u]) {
				vis[u] = true;
				for (int e = head[u]; e > 0; e = nxt[e]) {
					int v = to[e];
					long w = limit[e];
					if ((e & 1) == 0 && !vis[v] && dist[v] > d + w) {
						dist[v] = d + w;
						heap.add(new long[] { dist[v], v });
					}
				}
			}
		}
	}

	public static long compute() {
		if (1 == n) {
			return 0;
		}
		dijkstra(1);
		if (dist[n] == INF) {
			return 0;
		}
		// 保留可能构成最短路的边，其他边一律删掉
		for (int e = 2; e <= cntg; e += 2) {
			int u = to[e ^ 1];
			int v = to[e];
			long w = limit[e];
			if (dist[u] + w != dist[v]) {
				limit[e] = 0;
			}
		}
		return maxflow(1, n);
	}

	public static void main(String[] args) throws IOException {
		FastReader in = new FastReader(System.in);
		PrintWriter out = new PrintWriter(new OutputStreamWriter(System.out));
		int test = in.nextInt();
		for (int c = 1; c <= test; c++) {
			n = in.nextInt();
			m = in.nextInt();
			cntg = 1;
			for (int i = 1; i <= n; i++) {
				head[i] = 0;
			}
			for (int i = 1, u, v, w; i <= m; i++) {
				u = in.nextInt();
				v = in.nextInt();
				w = in.nextInt();
				addEdge(u, v, w);
				addEdge(v, u, 0);
			}
			out.println(compute());
		}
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
