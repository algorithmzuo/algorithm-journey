package class212;

// 星际战争，java版
// 一共有k个机甲，m件武器，机甲j的初始装甲值为a[j]，武器i的攻击力为b[i]
// 攻击是连续进行的，武器伤害值 = 攻击力 * 攻击秒数
// 机甲受到的累计伤害 >= 初始装甲值，机甲就会被摧毁
// 给定矩阵mat，mat[i][j]表示武器i是否能攻击机甲j
// 一件武器同一时刻只能攻击一个机甲，可以随时切换目标，不同武器可以同时攻击一个机甲
// 求摧毁所有机甲至少需要多少秒，答案允许的绝对误差为0.001秒，题目保证有解
// 1 <= k、m <= 50
// 1 <= a[j] <= 100000
// 1 <= b[i] <= 1000
// 测试链接 : https://www.luogu.com.cn/problem/P3324
// 提交以下的code，提交时请把类名改成"Main"，可以通过所有测试用例

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.util.Arrays;

public class Code04_StarWars1 {

	public static int MAXK = 51;
	public static int MAXN = 201;
	public static int MAXM = 3001;
	public static double INF = 1e18;
	public static int k, m, n, s, t;

	public static int[] a = new int[MAXK];
	public static int[] b = new int[MAXK];
	public static int[][] mat = new int[MAXK][MAXK];

	public static int[] head = new int[MAXN];
	public static int[] nxt = new int[MAXM << 1];
	public static int[] to = new int[MAXM << 1];
	public static double[] limit = new double[MAXM << 1];
	public static int cntg;

	public static int[] dis = new int[MAXN];
	public static int[] que = new int[MAXN];
	public static int[] cur = new int[MAXN];

	public static void addEdge(int u, int v, double w) {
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
				double lim = limit[e];
				if (dis[v] == n && lim > 0) {
					dis[v] = dis[u] + 1;
					que[++r] = v;
				}
			}
		}
	}

	public static double dfs(int u, double rest, int t) {
		if (u == t) {
			return rest;
		}
		double flow = 0;
		for (int e = cur[u]; e > 0 && rest > 0; e = nxt[e]) {
			cur[u] = e;
			int v = to[e];
			double lim = limit[e];
			if (dis[u] + 1 == dis[v] && lim > 0) {
				double k = dfs(v, Math.min(rest, lim), t);
				flow += k;
				rest -= k;
				limit[e] -= k;
				limit[e ^ 1] += k;
			}
		}
		return flow;
	}

	public static double maxflow(int s, int t) {
		double flow = 0;
		bfs(s);
		while (dis[t] != n) {
			flow += dfs(s, INF, t);
			bfs(s);
		}
		return flow;
	}

	// 检查能否在sec秒内摧毁所有机甲，sum为所有机甲的初始装甲值之和
	public static boolean check(double sec, double sum) {
		Arrays.fill(head, 1, n + 1, 0);
		cntg = 1;
		for (int i = 1; i <= m; i++) {
			// 武器i在x秒内最多造成的伤害值为 x * b[i]
			addEdge(s, i + k, sec * b[i]);
			addEdge(i + k, s, 0);
			for (int j = 1; j <= k; j++) {
				// 武器i可以攻击机甲j，那么a[j]点伤害就足够摧毁它
				if (mat[i][j] == 1) {
					addEdge(i + k, j, a[j]);
					addEdge(j, i + k, 0);
				}
			}
		}
		// 机甲j连向汇点，边的容量为a[j]，这条边满流表示机甲j被摧毁
		for (int j = 1; j <= k; j++) {
			addEdge(j, t, a[j]);
			addEdge(t, j, 0);
		}
		return maxflow(s, t) >= sum;
	}

	public static double compute() {
		double sum = 0;
		for (int i = 1; i <= k; i++) {
			sum += a[i];
		}
		double l = 0, r = sum;
		// 二分60次，精度足够达标了
		for (int i = 1; i <= 60; i++) {
			double mid = (l + r) / 2;
			if (check(mid, sum)) {
				r = mid;
			} else {
				l = mid;
			}
		}
		return l;
	}

	public static void main(String[] args) throws Exception {
		FastReader in = new FastReader(System.in);
		PrintWriter out = new PrintWriter(new OutputStreamWriter(System.out));
		k = in.nextInt();
		m = in.nextInt();
		// 机甲j编号为j，武器i编号为i + k
		n = k + m;
		s = ++n;
		t = ++n;
		for (int j = 1; j <= k; j++) {
			a[j] = in.nextInt();
		}
		for (int i = 1; i <= m; i++) {
			b[i] = in.nextInt();
		}
		for (int i = 1; i <= m; i++) {
			for (int j = 1; j <= k; j++) {
				mat[i][j] = in.nextInt();
			}
		}
		out.printf("%.4f\n", compute());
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