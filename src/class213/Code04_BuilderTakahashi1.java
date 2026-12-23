package class213;

// 建筑师高桥，java版
// 一共p个点，m条无向边，给定每条边的两个端点
// 保证图是连通的，没有重边和自环，1号点和p号点之间没有直接相连的边
// 给定破坏每个点的代价，点被破坏就不能通过了，1号点和p号点的代价为0
// 破坏1号点和p号点之外的其他点，希望使1号点和p号点不再连通
// 第一行打印最小的总代价，第二行打印破坏的点数，第三行打印这些点的编号
// 如果有多种最优方案，打印任意一种即可
// 3 <= p <= 100
// 1 <= 其他点的破坏代价 <= 10^9
// 测试链接 : https://atcoder.jp/contests/abc239/tasks/abc239_g
// 提交以下的code，提交时请把类名改成"Main"，可以通过所有测试用例

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;

public class Code04_BuilderTakahashi1 {

	public static int MAXN = 201;
	public static int MAXM = 10001;
	public static long INF = 1L << 60;
	public static int p, m, n;

	public static int[] head = new int[MAXN];
	public static int[] nxt = new int[MAXM << 1];
	public static int[] to = new int[MAXM << 1];
	public static long[] limit = new long[MAXM << 1];
	public static int cntg;

	public static int[] dis = new int[MAXN];
	public static int[] que = new int[MAXN];
	public static int[] cur = new int[MAXN];

	public static int[] ans = new int[MAXN];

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

	public static void main(String[] args) throws IOException {
		FastReader in = new FastReader(System.in);
		PrintWriter out = new PrintWriter(new OutputStreamWriter(System.out));
		p = in.nextInt();
		m = in.nextInt();
		// 点i的入点为i，出点为i + p
		n = p << 1;
		cntg = 1;
		// 点和点之间的边，容量设为INF
		for (int i = 1, u, v; i <= m; i++) {
			u = in.nextInt();
			v = in.nextInt();
			addEdge(u + p, v, INF);
			addEdge(v, u + p, 0);
			addEdge(v + p, u, INF);
			addEdge(u, v + p, 0);
		}
		// 拆点边的容量，表示点的破坏代价
		for (int i = 1, w; i <= p; i++) {
			w = in.nextInt();
			addEdge(i, i + p, w);
			addEdge(i + p, i, 0);
		}
		// 不能破坏1号点和p号点，所以最大流是从1的出点到p的入点
		out.println(maxflow(1 + p, p));
		int k = 0;
		for (int i = 2; i < p; i++) {
			// 入点属于源点阵营，出点属于汇点阵营，说明拆点边被割掉，该点是被破坏的点
			if (dis[i] != n && dis[i + p] == n) {
				ans[++k] = i;
			}
		}
		out.println(k);
		for (int i = 1; i <= k; i++) {
			out.print(ans[i] + " ");
		}
		out.println();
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
