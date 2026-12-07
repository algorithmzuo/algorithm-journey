package class211;

// 蜥蜴，java版
// 给定r行c列的地图，每个格子上的数字表示石柱高度，0表示没有石柱
// 有些石柱上站着一只蜥蜴，任何时刻一根石柱上最多有一只蜥蜴
// 蜥蜴每次可以跳到平面距离不超过d的另一根石柱上，如果能一步跳到地图外，就算逃走
// 每次起跳时，起点的石柱高度减1，高度降到0石柱就消失了，落点的石柱高度不变
// 求最少有多少只蜥蜴无法逃走
// 1 <= r、c <= 20
// 1 <= d <= 4
// 1 <= 石柱初始高度 <= 3
// 测试链接 : https://www.luogu.com.cn/problem/P2472
// 提交以下的code，提交时请把类名改成"Main"，可以通过所有测试用例

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;

public class Code04_Lizard1 {

	public static int MAXG = 21;
	public static int MAXN = 1001;
	public static int MAXM = 20001;
	public static int INF = 1 << 30;
	public static int n;

	public static int[][] height = new int[MAXG][MAXG];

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

	public static void main(String[] args) throws Exception {
		FastReader in = new FastReader(System.in);
		PrintWriter out = new PrintWriter(new OutputStreamWriter(System.out));
		int r = in.nextInt();
		int c = in.nextInt();
		int d = in.nextInt();
		// 格子(i, j)，入点 = (i - 1) * c + j，出点 = k + 入点
		int k = r * c;
		n = k << 1;
		int s = ++n;
		int t = ++n;
		cntg = 1;
		// 第一张图给出石柱高度
		char cha;
		for (int i = 1; i <= r; i++) {
			for (int j = 1; j <= c; j++) {
				int u = (i - 1) * c + j;
				cha = in.nextChar();
				height[i][j] = cha - '0';
				if (height[i][j] > 0) {
					// 拆点边的容量等于石柱的初始高度，表示最多能从这根石柱起跳几次
					addEdge(u, k + u, height[i][j]);
					addEdge(k + u, u, 0);
					// 如果跳一步就能逃走，就连向汇点，边的容量给INF
					if (i <= d || i + d > r || j <= d || j + d > c) {
						addEdge(k + u, t, INF);
						addEdge(t, k + u, 0);
					}
				}
			}
		}
		int total = 0;
		// 第二张图给出蜥蜴位置
		for (int i = 1; i <= r; i++) {
			for (int j = 1; j <= c; j++) {
				int u = (i - 1) * c + j;
				cha = in.nextChar();
				if (cha == 'L') {
					total++;
					addEdge(s, u, 1);
					addEdge(u, s, 0);
				}
			}
		}
		// 每个格子作为起点，枚举所有可能的落点
		for (int i = 1; i <= r; i++) {
			for (int j = 1; j <= c; j++) {
				int u = (i - 1) * c + j;
				if (height[i][j] > 0) {
					for (int x = 1; x <= r; x++) {
						for (int y = 1; y <= c; y++) {
							int v = (x - 1) * c + y;
							int dist = (x - i) * (x - i) + (y - j) * (y - j);
							// 不能起跳后落回原地，去往的格子有石柱，距离在d以内
							if (u != v && height[x][y] > 0 && dist <= d * d) {
								addEdge(k + u, v, INF);
								addEdge(v, k + u, 0);
							}
						}
					}
				}
			}
		}
		out.println(total - maxflow(s, t));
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

		char nextChar() throws IOException {
			int c;
			do {
				c = readByte();
			} while (c <= ' ' && c != -1);
			return (char) c;
		}

	}

}