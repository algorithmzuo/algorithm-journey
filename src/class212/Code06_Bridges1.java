package class212;

// 桥梁，java版
// 一共有p个岛屿，m座双向桥，岛屿编号1~p，桥编号1~m，题目保证图连通
// 任意两个岛屿之间最多有一座桥，桥的格式 u v x y，含义如下
// 桥的两个端点u、v，从u到v的风速为x，从v到u的风速为y
// 从1号岛出发，每座桥恰好经过一次，最后回到1号岛
// 一条路线的疲劳程度 = 沿途遇到的最大风速
// 求最小的疲劳程度，并且打印最小疲劳程度的路线，任意一条即可
// 如果无解，打印 "NIE"
// 如果有解，第一行打印最小的疲劳程度，第二行依次打印经过的m座桥的编号
// 2 <= p <= 1000    1 <= m <= 2000    1 <= x、y <= 1000
// 测试链接 : https://www.luogu.com.cn/problem/P3511
// 提交以下的code，提交时请把类名改成"Main"，可以通过所有测试用例

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;

public class Code06_Bridges1 {

	public static int MAXN = 2001;
	public static int MAXM = 5001;
	public static int INF = 1 << 30;
	public static int p, m, n;

	// 读入桥的信息，并且整理一下数据，保证 low[i] <= high[i]
	// 从a到b作为初始方向，风速为low，从b到a作为反转方向，风速为high
	public static int[] a = new int[MAXM];
	public static int[] b = new int[MAXM];
	public static int[] low = new int[MAXM];
	public static int[] high = new int[MAXM];

	// 出度、入度
	public static int[] outDeg = new int[MAXN];
	public static int[] inDeg = new int[MAXN];

	// 如果edgeId[i] > 0，说明第i座桥两个方向都能走，记录该桥对应的正向边编号
	// 如果edgeId[i] = 0，说明第i座桥只能按照风速小的方向走
	public static int[] edgeId = new int[MAXM];

	// 重建有向图之后，bridgeId[e]表示第e条边对应的原始桥的编号
	public static int[] bridgeId = new int[MAXM << 1];

	// 欧拉回路，记录经过的桥的编号
	public static int[] path = new int[MAXM];
	public static int cntp;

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
		int ans = 0;
		bfs(s);
		while (dis[t] != n) {
			ans += dfs(s, INF, t);
			bfs(s);
		}
		return ans;
	}

	public static void buildGraph(int x) {
		for (int i = 1; i <= n; i++) {
			head[i] = outDeg[i] = inDeg[i] = 0;
		}
		for (int i = 1, u, v; i <= m; i++) {
			// 风速小的方向，作为初始方向
			u = a[i];
			v = b[i];
			outDeg[u]++;
			inDeg[v]++;
			if (high[i] <= x) {
				// 两个方向都能走，可以反转
				addEdge(u, v, 1);
				edgeId[i] = cntg;
				addEdge(v, u, 0);
			} else {
				// 只能按照初始方向走
				edgeId[i] = 0;
			}
		}
	}

	public static boolean check(int x, int s, int t) {
		cntg = 1;
		buildGraph(x);
		int diff, w;
		int sum = 0;
		for (int i = 1; i <= p; i++) {
			diff = outDeg[i] - inDeg[i];
			if (diff == 0) {
				continue;
			}
			if ((diff & 1) != 0) {
				return false;
			}
			w = diff / 2;
			if (diff > 0) {
				addEdge(s, i, w);
				addEdge(i, s, 0);
				sum += w;
			} else {
				addEdge(i, t, -w);
				addEdge(t, i, 0);
			}
		}
		return maxflow(s, t) == sum;
	}

	// 根据最大流恢复每座桥的方向，重新建立有向图
	public static void rebuildGraph() {
		for (int i = 1; i <= n; i++) {
			head[i] = 0;
		}
		for (int i = 1, u, v, e; i <= m; i++) {
			u = a[i];
			v = b[i];
			e = edgeId[i];
			// 当前的边可以反转，又有实际流量，说明需要反转
			if (e > 0 && limit[e ^ 1] > 0) {
				addEdge(v, u, 0);
			} else {
				addEdge(u, v, 0);
			}
			bridgeId[cntg] = i;
		}
		for (int i = 1; i <= n; i++) {
			cur[i] = head[i];
		}
	}

	// 题目要求打印桥的编号，那么欧拉回路记录边即可
	public static void euler(int u) {
		for (int e = cur[u]; e > 0; e = cur[u]) {
			cur[u] = nxt[e];
			euler(to[e]);
			path[++cntp] = bridgeId[e];
		}
	}

	public static int compute() {
		n = p;
		int s = ++n;
		int t = ++n;
		int l = 0, r = 0;
		// 注意设置风速的下限，l = 所有桥的low数值的最大值
		// 因为每座桥都必须经过，所以需要保证每座桥的初始方向都能走
		for (int i = 1; i <= m; i++) {
			l = Math.max(l, low[i]);
			r = Math.max(r, high[i]);
		}
		int ans = -1;
		while (l <= r) {
			int mid = (l + r) >> 1;
			if (check(mid, s, t)) {
				ans = mid;
				r = mid - 1;
			} else {
				l = mid + 1;
			}
		}
		if (ans == -1) {
			return -1;
		}
		// ans一定是最优答案，但是后续的二分检查可能覆盖了最大流的结果
		// 所以重新跑一次check，然后去生成方案
		check(ans, s, t);
		rebuildGraph();
		cntp = 0;
		euler(1);
		return ans;
	}

	public static void main(String[] args) throws Exception {
		FastReader in = new FastReader(System.in);
		PrintWriter out = new PrintWriter(new OutputStreamWriter(System.out));
		p = in.nextInt();
		m = in.nextInt();
		for (int i = 1, u, v, x, y; i <= m; i++) {
			u = in.nextInt();
			v = in.nextInt();
			x = in.nextInt();
			y = in.nextInt();
			if (x <= y) {
				a[i] = u;
				b[i] = v;
				low[i] = x;
				high[i] = y;
			} else {
				a[i] = v;
				b[i] = u;
				low[i] = y;
				high[i] = x;
			}
		}
		int ans = compute();
		if (ans == -1) {
			out.println("NIE");
		} else {
			out.println(ans);
			for (int i = cntp; i >= 1; i--) {
				out.print(path[i] + " ");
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

		char nextChar() throws IOException {
			int c;
			do {
				c = readByte();
			} while (c <= ' ' && c != -1);
			return (char) c;
		}

	}

}
