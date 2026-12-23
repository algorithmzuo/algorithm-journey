package class213;

// 狼和羊的故事，java版
// 给定a行b列的矩阵，1表示狼的格子，2表示羊的格子，0表示空地
// 矩阵外围已经修好了篱笆，格子之间上下左右相邻
// 如果把两个相邻格子的公共边变成篱笆，代价为1，该边就不能直接穿过了
// 希望从任意狼的格子出发，都无法到达任何羊的格子
// 打印修建篱笆的最小总代价
// 1 <= a, b <= 100
// 测试链接 : https://www.luogu.com.cn/problem/P2598
// 提交以下的code，提交时请把类名改成"Main"，可以通过所有测试用例

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;

public class Code08_WolfSheepStory1 {

	public static int MAXN = 20001;
	public static int MAXM = 50001;
	public static int INF = 1 << 30;
	public static int a, b, n;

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
		a = in.nextInt();
		b = in.nextInt();
		n = a * b;
		// 源点侧表示狼的阵营，汇点侧表示羊的阵营
		// 空地自由选择阵营，不用和源点、汇点连边
		int s = ++n;
		int t = ++n;
		cntg = 1;
		for (int i = 1, op, u, v; i <= a; i++) {
			for (int j = 1; j <= b; j++) {
				op = in.nextInt();
				u = (i - 1) * b + j;
				// 狼和羊的阵营不可更改，即更改的代价极大
				if (op == 1) {
					addEdge(s, u, INF);
					addEdge(u, s, 0);
				}
				if (op == 2) {
					addEdge(u, t, INF);
					addEdge(t, u, 0);
				}
				// 不用四个方向都枚举，枚举上方和左侧即可
				// 两个相邻格子之间建立两条方向相反、容量都为1的有向边
				// 每条有向边建立正反两条边，两个格子属于不同阵营时，代价为1
				if (i > 1) {
					v = u - b;
					addEdge(u, v, 1);
					addEdge(v, u, 0);
					addEdge(v, u, 1);
					addEdge(u, v, 0);
				}
				if (j > 1) {
					v = u - 1;
					addEdge(u, v, 1);
					addEdge(v, u, 0);
					addEdge(v, u, 1);
					addEdge(u, v, 0);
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
