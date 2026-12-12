package class212;

// 不同的路线，java版
// 一共有n个点，m条有向边，给定每条边的起点和终点
// 每条路线都从1号点出发，到达n号点结束，可选的路线可能有很多
// 所有路线中，每条有向边最多使用一次，不同路线可以经过相同的点
// 先打印路线最多有几条，然后对每条路线打印如下两行信息
// 第一行打印经过点的数量，第二行按顺序打印点的编号
// 如果有多个合法方案，打印任意一个即可
// 2 <= n <= 500
// 1 <= m <= 1000
// 测试链接 : https://cses.fi/problemset/task/1711
// 提交整个文件，去掉开头包名，类名改为"Main"，文件名改为"Main.java"，可以通过所有测试用例

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.util.Arrays;

public class Code01_DistinctRoutes1 {

	public static int MAXN = 501;
	public static int MAXM = 1001;
	public static int INF = 1 << 30;
	public static int n;

	public static boolean[] vis = new boolean[MAXN];
	public static int[] path = new int[MAXN];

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

	// 从最大流中取出一条路线，当前来到u，u是路线第i个点
	// 如果能走到汇点t，返回整条路线经过点的数量，否则返回0
	public static int getPath(int u, int i, int t) {
		path[i] = u;
		if (u == t) {
			return i;
		}
		vis[u] = true;
		for (int e = head[u]; e > 0; e = nxt[e]) {
			int v = to[e];
			// 边的编号为偶数，说明该边为原图的正向边
			// 反向边有剩余容量，说明该边有实际流量通过
			// 跳过已经访问过的点，只沿着有流量的正向边走，避免转圈
			if ((e & 1) == 0 && limit[e ^ 1] > 0 && !vis[v]) {
				int size = getPath(v, i + 1, t);
				if (size > 0) {
					limit[e]++;
					limit[e ^ 1]--;
					return size;
				}
			}
		}
		return 0;
	}

	public static void main(String[] args) throws Exception {
		FastReader in = new FastReader(System.in);
		PrintWriter out = new PrintWriter(new OutputStreamWriter(System.out));
		n = in.nextInt();
		int m = in.nextInt();
		int s = 1;
		int t = n;
		cntg = 1;
		for (int i = 1, u, v; i <= m; i++) {
			u = in.nextInt();
			v = in.nextInt();
			addEdge(u, v, 1);
			addEdge(v, u, 0);
		}
		int k = maxflow(s, t);
		out.println(k);
		// 每取出一条路线，剩余流量就减少1，一共取出k条路线
		for (int i = 1; i <= k; i++) {
			Arrays.fill(vis, 1, n + 1, false);
			int len = getPath(s, 1, t);
			out.println(len);
			for (int j = 1; j <= len; j++) {
				out.print(path[j] + " ");
			}
			out.println();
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