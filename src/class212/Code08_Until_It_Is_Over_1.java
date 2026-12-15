package class212;

// 直到结束，java版
// 序列长度为p，每个位置的初始值为1，当一个位置的值等于k时，认为该位置达标
// 给出m种操作，操作的顺序可以任意安排，同一个位置可以操作多次
// 每种操作都有使用次数上限w，所有位置共用该操作的次数上限
// 操作 1 w a b     : 任选值为a的一个位置，值变成b
// 操作 2 w a b c   : 任选值在[a, b]范围内的一个位置，值变成c
// 操作 3 w a c d   : 任选值为a的一个位置，值变成[c, d]范围内的任意值
// 操作 4 w a b c d : 任选值在[a, b]范围内的一个位置，值变成[c, d]范围内的任意值
// 数据保证a、b、c、d都在[1, k]范围内，操作都是随机生成，求最多能让多少个位置达标
// 1 <= p <= 10^7    1 <= m <= 2 * 10^4    1 <= k、w <= 10^5
// 测试链接 : https://www.luogu.com.cn/problem/P5029
// 提交以下的code，提交时请把类名改成"Main"，可以通过所有测试用例

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;

public class Code08_Until_It_Is_Over_1 {

	public static int MAXN = 500001;
	public static int MAXM = 2000001;
	public static int INF = 1 << 30;
	public static int p, m, k, n;

	public static int[] head = new int[MAXN];
	public static int[] nxt = new int[MAXM << 1];
	public static int[] to = new int[MAXM << 1];
	public static int[] limit = new int[MAXM << 1];
	public static int cntg;

	public static int[] dis = new int[MAXN];
	public static int[] que = new int[MAXN];
	public static int[] cur = new int[MAXN];

	// 线段树优化建图
	public static int[] ls = new int[MAXN];
	public static int[] rs = new int[MAXN];
	public static int rootOut, rootIn;
	public static int cntt;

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
				int f = dfs(v, Math.min(rest, lim), t);
				flow += f;
				rest -= f;
				limit[e] -= f;
				limit[e ^ 1] += f;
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

	// 建立出树，下层连向上层，用于区间连向单点
	public static int buildOut(int l, int r) {
		int rt;
		if (l == r) {
			rt = l;
		} else {
			rt = ++cntt;
			int mid = (l + r) >> 1;
			ls[rt] = buildOut(l, mid);
			rs[rt] = buildOut(mid + 1, r);
			addEdge(ls[rt], rt, INF);
			addEdge(rt, ls[rt], 0);
			addEdge(rs[rt], rt, INF);
			addEdge(rt, rs[rt], 0);
		}
		return rt;
	}

	// 建立入树，上层连向下层，用于单点连向区间
	public static int buildIn(int l, int r) {
		int rt;
		if (l == r) {
			rt = l;
		} else {
			rt = ++cntt;
			int mid = (l + r) >> 1;
			ls[rt] = buildIn(l, mid);
			rs[rt] = buildIn(mid + 1, r);
			addEdge(rt, ls[rt], INF);
			addEdge(ls[rt], rt, 0);
			addEdge(rt, rs[rt], INF);
			addEdge(rs[rt], rt, 0);
		}
		return rt;
	}

	public static void xToRange(int jobx, int jobl, int jobr, int l, int r, int i) {
		if (jobl <= l && r <= jobr) {
			addEdge(jobx, i, INF);
			addEdge(i, jobx, 0);
		} else {
			int mid = (l + r) >> 1;
			if (jobl <= mid) {
				xToRange(jobx, jobl, jobr, l, mid, ls[i]);
			}
			if (jobr > mid) {
				xToRange(jobx, jobl, jobr, mid + 1, r, rs[i]);
			}
		}
	}

	public static void rangeToX(int jobl, int jobr, int jobx, int l, int r, int i) {
		if (jobl <= l && r <= jobr) {
			addEdge(i, jobx, INF);
			addEdge(jobx, i, 0);
		} else {
			int mid = (l + r) >> 1;
			if (jobl <= mid) {
				rangeToX(jobl, jobr, jobx, l, mid, ls[i]);
			}
			if (jobr > mid) {
				rangeToX(jobl, jobr, jobx, mid + 1, r, rs[i]);
			}
		}
	}

	// [a, b]范围内的任意值，都能变成[c, d]范围内的任意值，使用次数上限为w
	public static void rangeToRange(int a, int b, int c, int d, int w) {
		int x = ++cntt;
		int y = ++cntt;
		rangeToX(a, b, x, 1, k, rootOut);
		xToRange(y, c, d, 1, k, rootIn);
		// 所有使用该操作的流量都经过x -> y，所以这条边的容量设置为w
		addEdge(x, y, w);
		addEdge(y, x, 0);
	}

	public static void main(String[] args) throws Exception {
		FastReader in = new FastReader(System.in);
		PrintWriter out = new PrintWriter(new OutputStreamWriter(System.out));
		p = in.nextInt();
		m = in.nextInt();
		k = in.nextInt();
		cntg = 1;
		cntt = k;
		rootOut = buildOut(1, k);
		rootIn = buildIn(1, k);
		for (int i = 1, op, w, a, b, c, d; i <= m; i++) {
			op = in.nextInt();
			w = in.nextInt();
			if (op == 1) {
				a = in.nextInt();
				b = in.nextInt();
				rangeToRange(a, a, b, b, w);
			} else if (op == 2) {
				a = in.nextInt();
				b = in.nextInt();
				c = in.nextInt();
				rangeToRange(a, b, c, c, w);
			} else if (op == 3) {
				a = in.nextInt();
				c = in.nextInt();
				d = in.nextInt();
				rangeToRange(a, a, c, d, w);
			} else {
				a = in.nextInt();
				b = in.nextInt();
				c = in.nextInt();
				d = in.nextInt();
				rangeToRange(a, b, c, d, w);
			}
		}
		n = cntt;
		int s = ++n;
		int t = ++n;
		addEdge(s, 1, p);
		addEdge(1, s, 0);
		addEdge(k, t, p);
		addEdge(t, k, 0);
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
