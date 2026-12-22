package class213;

// 有线电视网络，java版
// 一共p个点，m条无向边，点编号从0到p-1，边格式为"(u,v)"，u < v
// 如果破坏一个点，那么和该点相连的所有边都会失效
// 希望破坏若干个点，使得剩下的点中，至少有两个点是不连通的
// 打印最少需要破坏的点数，如果原图不连通打印0
// 如果无论怎么破坏，剩余的图都连通，打印p
// 特别规定，没有点的图和只有一个点的图是连通的
// 可能包含多组测试数据，测试组数会给出，最多20组
// 0 <= p <= 50
// 测试链接 : https://www.luogu.com.cn/problem/SP300
// 测试链接 : https://www.spoj.com/problems/CABLETV/
// 提交以下的code，提交时请把类名改成"Main"，可以通过所有测试用例

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;

public class Code03_CableTV1 {

	public static int MAXN = 101;
	public static int MAXM = 3001;
	public static int INF = 1 << 30;
	public static int p, m, n;

	public static boolean[][] graph = new boolean[MAXN][MAXN];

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

	public static int compute() {
		int ans = p;
		for (int i = 1; i <= p; i++) {
			for (int j = i + 1; j <= p; j++) {
				if (!graph[i][j]) {
					// 恢复初始容量
					for (int e = 2; e <= cntg; e += 2) {
						limit[e] += limit[e ^ 1];
						limit[e ^ 1] = 0;
					}
					ans = Math.min(ans, maxflow(i + p, j));
					if (ans == 0) {
						return 0;
					}
				}
			}
		}
		return ans;
	}

	public static void main(String[] args) throws IOException {
		FastReader in = new FastReader(System.in);
		PrintWriter out = new PrintWriter(new OutputStreamWriter(System.out));
		int test = in.nextInt();
		for (int c = 1; c <= test; c++) {
			p = in.nextInt();
			m = in.nextInt();
			n = p << 1;
			cntg = 1;
			for (int i = 1; i <= p; i++) {
				for (int j = 1; j <= p; j++) {
					graph[i][j] = false;
				}
			}
			for (int i = 1; i <= n; i++) {
				head[i] = 0;
			}
			for (int i = 1; i <= p; i++) {
				addEdge(i, i + p, 1);
				addEdge(i + p, i, 0);
			}
			for (int i = 1, u, v; i <= m; i++) {
				u = in.nextInt();
				v = in.nextInt();
				u++;
				v++;
				if (!graph[u][v]) {
					graph[u][v] = true;
					graph[v][u] = true;
					addEdge(u + p, v, INF);
					addEdge(v, u + p, 0);
					addEdge(v + p, u, INF);
					addEdge(u, v + p, 0);
				}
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

		// 跳过无效字符，读取整数
		int nextInt() throws IOException {
			int c;
			do {
				c = readByte();
			} while ((c < '0' || c > '9') && c != '-' && c != -1);
			if (c == -1) {
				return -1;
			}
			boolean neg = false;
			if (c == '-') {
				neg = true;
				c = readByte();
			}
			int val = 0;
			while (c >= '0' && c <= '9') {
				val = val * 10 + (c - '0');
				c = readByte();
			}
			return neg ? -val : val;
		}

	}

}
