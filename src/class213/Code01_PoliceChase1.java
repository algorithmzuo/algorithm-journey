package class213;

// 警察追捕，java版
// 一共n个点，m条无向边，图中没有重边，给定每条边的两个端点
// 希望删除最少的边，使1号点和n号点不再连通
// 第一行打印最少需要删除的边数k
// 然后每行打印一条被删除的边的两个端点
// 如果有多种最优方案，打印任意一种即可
// 2 <= n <= 500
// 1 <= m <= 1000
// 测试链接 : https://cses.fi/problemset/task/1695
// 提交文件执行，去掉开头包名，类名改为"Main"，文件名改为"Main.java"，可以通过所有测试用例

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;

public class Code01_PoliceChase1 {

	public static int MAXN = 501;
	public static int MAXM = 2001;
	public static int INF = 1 << 30;
	public static int n, m;

	public static int[] head = new int[MAXN];
	public static int[] nxt = new int[MAXM << 1];
	public static int[] to = new int[MAXM << 1];
	public static int[] limit = new int[MAXM << 1];
	public static int cntg;

	public static int[] dis = new int[MAXN];
	public static int[] que = new int[MAXN];
	public static int[] cur = new int[MAXN];

	public static void addEdge(int u, int v, int w) {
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
				int lim = limit[e];
				if (dis[v] == n && lim > 0) {
					dis[v] = dis[u] + 1;
					que[++r] = v;
				}
			}
		}
	}

	public static int dfs(int u, int rest, int t) {
		if (u == t) {
			return rest;
		}
		int flow = 0;
		for (int e = cur[u]; e > 0 && rest > 0; e = nxt[e]) {
			cur[u] = e;
			int v = to[e];
			int lim = limit[e];
			if (dis[u] + 1 == dis[v] && lim > 0) {
				int k = dfs(v, Math.min(rest, lim), t);
				flow += k;
				rest -= k;
				limit[e] -= k;
				limit[e ^ 1] += k;
			}
		}
		return flow;
	}

	public static int maxflow(int s, int t) {
		int flow = 0;
		bfs(s);
		while (dis[t] != n) {
			flow += dfs(s, INF, t);
			bfs(s);
		}
		return flow;
	}

	public static void main(String[] args) throws IOException {
		FastReader in = new FastReader(System.in);
		PrintWriter out = new PrintWriter(new OutputStreamWriter(System.out));
		n = in.nextInt();
		m = in.nextInt();
		cntg = 1;
		// 每条无向边拆成两条容量为1的有向边
		// 每条有向边建立正反两条边
		for (int i = 1, u, v; i <= m; i++) {
			u = in.nextInt();
			v = in.nextInt();
			addEdge(u, v, 1);
			addEdge(v, u, 0);
			addEdge(v, u, 1);
			addEdge(u, v, 0);
		}
		out.println(maxflow(1, n));
		// 最后一次bfs，在残量网络中从源点出发，能到达的点是源点阵营，其余点是汇点阵营
		for (int u = 1; u <= n; u++) {
			if (dis[u] != n) {
				for (int e = head[u]; e > 0; e = nxt[e]) {
					int v = to[e];
					// 只关心正向边，反向边忽略
					// dis[u] != n，说明源点能到u
					// dis[v] == n，说明源点不能到v
					// 那么当前的边被割掉了
					if ((e & 1) == 0 && dis[v] == n) {
						out.println(u + " " + v);
					}
				}
			}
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
