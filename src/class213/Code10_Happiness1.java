package class213;

// 幸福感，java版
// 班上的座位排成a行b列，每个同学都要选择文科或者理科
// 给定每个同学选文科的喜悦值、选理科的喜悦值
// 任意两个上下相邻或者左右相邻的同学，都是一对好朋友
// 给定每对好朋友都选文科的额外喜悦值、都选理科的额外喜悦值
// 如果两个好朋友选择不同，那么没有额外喜悦值
// 确定每个同学的选择，打印能获得的最大喜悦值总和
// 1 <= a, b <= 100
// 0 <= 喜悦值 <= 5000
// 测试链接 : https://www.luogu.com.cn/problem/P1646
// 提交以下的code，提交时请把类名改成"Main"，可以通过所有测试用例

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;

public class Code10_Happiness1 {

	public static int MAXN = 20001;
	public static int MAXM = 100001;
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

	// u和v都选文科，才能获得额外的w
	// 如果u选理科，割掉s到u的边，损失w
	// 如果u选文科、v选理科，割掉u到v的边，损失w
	// 两种情况互斥，所以这份喜悦值最多损失一次
	public static void bothArt(int u, int v, int w, int s) {
		addEdge(s, u, w);
		addEdge(u, s, 0);
		addEdge(u, v, w);
		addEdge(v, u, 0);
	}

	// u和v都选理科，才能获得额外的w
	// 如果u选文科，割掉u到t的边，损失w
	// 如果u选理科、v选文科，割掉v到u的边，损失w
	// 两种情况互斥，所以这份喜悦值最多损失一次
	public static void bothScience(int u, int v, int w, int t) {
		addEdge(u, t, w);
		addEdge(t, u, 0);
		addEdge(v, u, w);
		addEdge(u, v, 0);
	}

	public static void main(String[] args) throws IOException {
		FastReader in = new FastReader(System.in);
		PrintWriter out = new PrintWriter(new OutputStreamWriter(System.out));
		a = in.nextInt();
		b = in.nextInt();
		// 源点侧表示选择文科，汇点侧表示选择理科
		n = a * b;
		int s = ++n;
		int t = ++n;
		cntg = 1;
		// 累加六个矩阵的所有喜悦值
		int sum = 0;
		// 第一个矩阵，每个同学选文科
		for (int i = 1, u, w; i <= a; i++) {
			for (int j = 1; j <= b; j++) {
				u = (i - 1) * b + j;
				w = in.nextInt();
				sum += w;
				addEdge(s, u, w);
				addEdge(u, s, 0);
			}
		}
		// 第二个矩阵，每个同学选理科
		for (int i = 1, u, w; i <= a; i++) {
			for (int j = 1; j <= b; j++) {
				u = (i - 1) * b + j;
				w = in.nextInt();
				sum += w;
				addEdge(u, t, w);
				addEdge(t, u, 0);
			}
		}
		// 第三个矩阵，任意两个上下相邻的同学都选文科
		for (int i = 1, u, v, w; i < a; i++) {
			for (int j = 1; j <= b; j++) {
				u = (i - 1) * b + j;
				v = u + b;
				w = in.nextInt();
				sum += w;
				bothArt(u, v, w, s);
			}
		}
		// 第四个矩阵，任意两个上下相邻的同学都选理科
		for (int i = 1, u, v, w; i < a; i++) {
			for (int j = 1; j <= b; j++) {
				u = (i - 1) * b + j;
				v = u + b;
				w = in.nextInt();
				sum += w;
				bothScience(u, v, w, t);
			}
		}
		// 第五个矩阵，任意两个左右相邻的同学都选文科
		for (int i = 1, u, v, w; i <= a; i++) {
			for (int j = 1; j < b; j++) {
				u = (i - 1) * b + j;
				v = u + 1;
				w = in.nextInt();
				sum += w;
				bothArt(u, v, w, s);
			}
		}
		// 第六个矩阵，任意两个左右相邻的同学都选理科
		for (int i = 1, u, v, w; i <= a; i++) {
			for (int j = 1; j < b; j++) {
				u = (i - 1) * b + j;
				v = u + 1;
				w = in.nextInt();
				sum += w;
				bothScience(u, v, w, t);
			}
		}
		// 所有喜悦值之和 - 最小割(最小损失) = 能获得的最大喜悦值总和
		out.println(sum - maxflow(s, t));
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
