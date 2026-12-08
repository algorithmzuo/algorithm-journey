package class211;

// 家园，java版
// 地球站点编号为0，月球站点编号为-1，地月之间有p个太空站点，编号1~p
// 一共m艘飞船，每艘飞船的数据格式 cap siz <siz个编号>，含义如下
// 载客上限为cap，航线是siz个站点组成的环，给出陆续通过的站点
// 初始是0时刻，每艘飞船都在各自航线第一个站点的位置
// 每过1个单位时间，每艘飞船前进一站，到达末站后会回到首站
// 站点可以容纳任意人数，人能在站点等候，或者在飞船停靠时上下船或者换船
// 初始时k个人都在地球，求所有人送到月球的最短用时，无解则打印0
// 1 <= p <= 13    1 <= m <= 20    1 <= k <= 50
// 测试链接 : https://www.luogu.com.cn/problem/P2754
// 提交以下的code，提交时请把类名改成"Main"，可以通过所有测试用例

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;

public class Code07_Home1 {

	public static int MAXT = 31;
	public static int MAXN = 20001;
	public static int MAXM = 50001;
	public static int INF = 1 << 30;
	public static int n;

	// 每艘飞船的数据
	public static int[] cap = new int[MAXT];
	public static int[] siz = new int[MAXT];
	public static int[][] route = new int[MAXT][MAXT];

	// 并查集检查地球和月球是否连通
	public static int[] fa = new int[MAXT];
	// preNode[i]表示站点i在上一时刻的状态节点编号
	public static int[] preNode = new int[MAXT];
	// curNode[i]表示站点i在当前时刻的状态节点编号
	public static int[] curNode = new int[MAXT];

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

	public static int find(int x) {
		if (x != fa[x]) {
			fa[x] = find(fa[x]);
		}
		return fa[x];
	}

	public static boolean check(int p, int m) {
		for (int i = 1; i <= p + 2; i++) {
			fa[i] = i;
		}
		for (int i = 1; i <= m; i++) {
			// 只关心载客上限 > 0的航线
			if (cap[i] > 0) {
				for (int j = 2; j <= siz[i]; j++) {
					fa[find(route[i][1])] = find(route[i][j]);
				}
			}
		}
		return find(p + 1) == find(p + 2);
	}

	public static int compute(int p, int m, int k) {
		n = p + 2;
		cntg = 1;
		int s = ++n;
		int t = ++n;
		int earth = p + 1;
		int moon = p + 2;
		addEdge(s, earth, k);
		addEdge(earth, s, 0);
		addEdge(moon, t, k);
		addEdge(t, moon, 0);
		// 地球和月球，不需要建立不同状态，固定编号即可
		preNode[earth] = curNode[earth] = earth;
		preNode[moon] = curNode[moon] = moon;
		// 每个太空站，不同时刻需要建立不同状态，先分配初始状态
		for (int i = 1; i <= p; i++) {
			curNode[i] = i;
		}
		int flow = 0;
		int day = 0;
		while (flow != k) {
			day++;
			// 每过一天，当前状态变成之前状态
			for (int i = 1; i <= p; i++) {
				preNode[i] = curNode[i];
			}
			// 每个太空站获得新状态，在太空站等一天的人，从之前状态流入当前状态
			for (int i = 1; i <= p; i++) {
				curNode[i] = ++n;
				addEdge(preNode[i], curNode[i], INF);
				addEdge(curNode[i], preNode[i], 0);
			}
			// 枚举每艘飞船
			for (int i = 1; i <= m; i++) {
				// 第day天，站点source，飞到，站点target
				int source = route[i][(day - 1) % siz[i] + 1];
				int target = route[i][day % siz[i] + 1];
				// 之前时刻的出发站，连向，当前时刻的到达站
				addEdge(preNode[source], curNode[target], cap[i]);
				addEdge(curNode[target], preNode[source], 0);
			}
			// 保留之前的残量网络，调用maxflow求新增的到达人数
			flow += maxflow(s, t);
		}
		return day;
	}

	public static void main(String[] args) throws Exception {
		FastReader in = new FastReader(System.in);
		PrintWriter out = new PrintWriter(new OutputStreamWriter(System.out));
		int p = in.nextInt();
		int m = in.nextInt();
		int k = in.nextInt();
		for (int i = 1; i <= m; i++) {
			cap[i] = in.nextInt();
			siz[i] = in.nextInt();
			for (int j = 1; j <= siz[i]; j++) {
				route[i][j] = in.nextInt();
				// 地球站点编号0，改为p + 1
				if (route[i][j] == 0) {
					route[i][j] = p + 1;
				}
				// 月球站点编号-1，改为p + 2
				if (route[i][j] == -1) {
					route[i][j] = p + 2;
				}
			}
		}
		if (check(p, m)) {
			out.println(compute(p, m, k));
		} else {
			out.println(0);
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