package class213;

// 最优标记，java版
// 一共p个点，点权是非负整数，一共m条无向边，给定每条边的两个端点
// 给定k个不同的点编号，以及对应的点权，你可以设置剩下点的点权
// 每条边的边权为两端点权的异或值，先保证所有边的边权之和最小，再保证所有点的点权之和最小
// 按照编号从小到大，依次打印点权，每行一个，找到任意一种最优方案即可
// 0 <= 点权 <= 2^31 - 1
// 1 <= p <= 500
// 0 <= m <= 3000
// 测试链接 : https://www.luogu.com.cn/problem/SP839
// 测试链接 : https://www.spoj.com/problems/OPTM/
// 提交以下的code，提交时请把类名改成"Main"，可以通过所有测试用例

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;

public class Code09_OptimalMarks1 {

	public static int MAXN = 1001;
	public static int MAXM = 10001;
	public static int INF = 1 << 30;
	public static int p, m, n;

	// 每条边的两个端点
	public static int[] a = new int[MAXM];
	public static int[] b = new int[MAXM];

	// init[i]表示初始给定的点权，-1表示没有给定
	public static int[] init = new int[MAXN];

	// ans[i]表示最终确定的点权
	public static int[] ans = new int[MAXN];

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

	public static void compute() {
		n = p;
		int s = ++n;
		int t = ++n;
		// 每一位可以独立设置，每次处理一位
		for (int bit = 0; bit <= 30; bit++) {
			// 每次重新建图
			cntg = 1;
			for (int i = 1; i <= n; i++) {
				head[i] = 0;
			}
			// 源点侧表示当前位为1，汇点侧表示当前位为0，初始给定点权就不能改变阵营
			for (int i = 1; i <= p; i++) {
				if (init[i] != -1) {
					if ((init[i] & (1 << bit)) != 0) {
						addEdge(s, i, INF);
						addEdge(i, s, 0);
					} else {
						addEdge(i, t, INF);
						addEdge(t, i, 0);
					}
				}
			}
			// 一条边的两个端点在当前位上不同，才会对边权和贡献 (1 << bit)
			// 所以需要让这样的边尽量少，也就是求解最小割，注意两个方向连边
			for (int i = 1; i <= m; i++) {
				addEdge(a[i], b[i], 1);
				addEdge(b[i], a[i], 0);
				addEdge(b[i], a[i], 1);
				addEdge(a[i], b[i], 0);
			}
			maxflow(s, t);
			// 跑完最大流之后，在最后的残量网络中，找到从源点出发能到达的所有点
			// 在所有最小割方案中，这些点构成最小的源点侧点集，即源点侧最小性
			// 只让这些点的当前位为1，其他点的当前位为0
			// 在最小割的前提下，保证当前位为1的点最少
			// 每一位都这样处理，就能在边权和最小的前提下，保证点权和最小
			for (int i = 1; i <= p; i++) {
				if (dis[i] != n) {
					ans[i] |= 1 << bit;
				}
			}
		}
	}

	public static void main(String[] args) throws IOException {
		FastReader in = new FastReader(System.in);
		PrintWriter out = new PrintWriter(new OutputStreamWriter(System.out));
		int test = in.nextInt();
		for (int c = 1; c <= test; c++) {
			p = in.nextInt();
			m = in.nextInt();
			for (int i = 1; i <= m; i++) {
				a[i] = in.nextInt();
				b[i] = in.nextInt();
			}
			for (int i = 1; i <= p; i++) {
				init[i] = -1;
				ans[i] = 0;
			}
			int k = in.nextInt();
			for (int i = 1, u; i <= k; i++) {
				u = in.nextInt();
				init[u] = in.nextInt();
			}
			compute();
			for (int i = 1; i <= p; i++) {
				out.println(ans[i]);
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
