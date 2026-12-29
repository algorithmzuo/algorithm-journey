package class213;

// 善意的投票，java版
// 一共p个小朋友，编号从1到p，通过投票决定是否睡午觉
// 给定每个小朋友的原本意愿，1表示同意，0表示反对
// 一共m对好朋友，给定每对好朋友的编号，保证没有重复对
// 每有一个小朋友的实际投票和原本意愿不相同，冲突数加1
// 每有一对好朋友的实际投票不相同，冲突数加1
// 每个小朋友都可以选择投1或者投0，打印最小的冲突数
// 2 <= p <= 300
// 1 <= m <= p * (p - 1) / 2
// 测试链接 : https://www.luogu.com.cn/problem/P2057
// 提交以下的code，提交时请把类名改成"Main"，可以通过所有测试用例

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;

public class Code07_GoodwillVote1 {

	public static int MAXN = 501;
	public static int MAXM = 100001;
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
		m = in.nextInt();
		n = p;
		int s = ++n;
		int t = ++n;
		cntg = 1;
		// 源点侧表示实际投1，汇点侧表示实际投0
		// 原本想投1，实际投0时，割掉s到i的边，代价为1
		// 原本想投0，实际投1时，割掉i到t的边，代价为1
		for (int i = 1, v; i <= p; i++) {
			v = in.nextInt();
			if (v == 1) {
				addEdge(s, i, 1);
				addEdge(i, s, 0);
			} else {
				addEdge(i, t, 1);
				addEdge(t, i, 0);
			}
		}
		// 好朋友之间建立两条方向相反、容量都为1的有向边
		// 因为无法确定两人最终分别属于哪个阵营
		// 两人属于相同阵营，代价固然为0
		// 但是如果两人属于不同阵营，最小割又只算源点阵营到汇点阵营的那条边
		// 所以为了不漏算分离代价，一定要连双向边
		// 而且只有一个方向的边会计入最小割，所以也不会算重
		for (int i = 1, u, v; i <= m; i++) {
			u = in.nextInt();
			v = in.nextInt();
			addEdge(u, v, 1);
			addEdge(v, u, 0);
			addEdge(v, u, 1);
			addEdge(u, v, 0);
		}
		// 每种投票方案的冲突数等于对应的割容量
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
