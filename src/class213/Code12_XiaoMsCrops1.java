package class213;

// 小M的作物，java版
// 一共p种作物，每种作物都要选择耕地A或者耕地B
// 给定每种作物在耕地A的收益，再给定每种作物在耕地B的收益
// 然后给定m个组合，格式 k c d <k个作物的编号>，含义如下
// 如果这k种作物都种在A，额外获得c的收益
// 如果这k种作物都种在B，额外获得d的收益
// 如果这k种作物没有种在一起，该组合没有额外收益
// 打印能获得的最大收益总和
// 1 <= k < p <= 1000
// 1 <= m <= 1000
// 0 <= 收益值 <= 1000
// 测试链接 : https://www.luogu.com.cn/problem/P1361
// 提交以下的code，提交时请把类名改成"Main"，可以通过所有测试用例

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;

public class Code12_XiaoMsCrops1 {

	public static int MAXN = 5001;
	public static int MAXM = 3000001;
	public static int INF = 1 << 30;
	public static int p, m, n;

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
		p = in.nextInt();
		n = p;
		int s = ++n;
		int t = ++n;
		cntg = 1;
		int sum = 0;
		// 源点阵营表示种在A，汇点阵营表示种在B
		// 如果作物i种在B，割掉源点到i的边，损失为w
		for (int i = 1, w; i <= p; i++) {
			w = in.nextInt();
			sum += w;
			addEdge(s, i, w);
			addEdge(i, s, 0);
		}
		// 如果作物i种在A，割掉i到汇点的边，损失为w
		for (int i = 1, w; i <= p; i++) {
			w = in.nextInt();
			sum += w;
			addEdge(i, t, w);
			addEdge(t, i, 0);
		}
		m = in.nextInt();
		for (int i = 1, k, c, d, x, y; i <= m; i++) {
			k = in.nextInt();
			c = in.nextInt();
			d = in.nextInt();
			sum += c + d;
			// 建立两个辅助点，x负责都种在A的额外收益，y负责都种在B的额外收益
			x = ++n;
			y = ++n;
			addEdge(s, x, c);
			addEdge(x, s, 0);
			addEdge(y, t, d);
			addEdge(t, y, 0);
			for (int j = 1, u; j <= k; j++) {
				u = in.nextInt();
				// 源点到x已经连边，x到该组合的每个点，都连容量为INF的边
				// 最小割不会切掉容量为INF的边
				// 所以只要有一种作物属于汇点阵营，x就一定属于汇点阵营
				// 此时s到x的边被割掉，只损失一次c
				addEdge(x, u, INF);
				addEdge(u, x, 0);
				// y到汇点已经连边，该组合的每个点到y，都连容量为INF的边
				// 最小割不会切掉容量为INF的边
				// 所以只要有一种作物属于源点阵营，y就一定属于源点阵营
				// 此时y到t的边被割掉，只损失一次d
				addEdge(u, y, INF);
				addEdge(y, u, 0);
			}
		}
		// 收益上限 - 最小损失 = 能获得的最大收益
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
