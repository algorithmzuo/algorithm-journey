package class213;

// 破坏，java版
// 一共n个点，m条无向边，图中没有重边，给定每条边的两个端点和权值
// 破坏一条边的代价为该边的边权，希望破坏若干边，能使1号点和2号点不连通
// 要求破坏的总代价最小，打印每条被破坏的边的两个端点，输出任意一种最优方案
// 包含多组测试数据，每组测试结果打印后，额外打印一个空行
// 2 <= n <= 50
// 1 <= m <= 500
// 1 <= w <= 40000000
// 测试链接 : https://www.luogu.com.cn/problem/UVA10480
// 测试链接 : https://onlinejudge.org/index.php?option=com_onlinejudge&Itemid=8&category=16&page=show_problem&problem=1421
// 提交以下的code，提交时请把类名改成"Main"，可以通过所有测试用例

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;

public class Code02_Sabotage1 {

	public static int MAXN = 51;
	public static int MAXM = 1001;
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
		n = in.nextInt();
		m = in.nextInt();
		while (n != 0 || m != 0) {
			cntg = 1;
			for (int i = 1; i <= n; i++) {
				head[i] = 0;
			}
			// 每条无向边拆成两条容量为w的有向边
			// 每条有向边建立正反两条边
			for (int i = 1, u, v, w; i <= m; i++) {
				u = in.nextInt();
				v = in.nextInt();
				w = in.nextInt();
				addEdge(u, v, w);
				addEdge(v, u, 0);
				addEdge(v, u, w);
				addEdge(u, v, 0);
			}
			// 1号点是源点，2号点是汇点
			maxflow(1, 2);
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
			out.println();
			n = in.nextInt();
			m = in.nextInt();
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
