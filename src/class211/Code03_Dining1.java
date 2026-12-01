package class211;

// 晚餐，java版
// 一共k头奶牛，f种食物，d种饮料，每种食物和每种饮料都只有一份
// 每头奶牛给出喜欢食物的种数和饮料的种数，再给出喜欢食物的编号和饮料的编号
// 一头奶牛同时得到一份喜欢的食物和一份喜欢的饮料，才算得到满足
// 求最多能让多少头奶牛得到满足
// 1 <= k、f、d <= 100
// 测试链接 : https://www.luogu.com.cn/problem/P2891
// 提交以下的code，提交时请把类名改成"Main"，可以通过所有测试用例

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;

public class Code03_Dining1 {

	public static int MAXN = 501;
	public static int MAXM = 30001;
	public static long INF = 1L << 60;
	public static int n;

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

	public static long dfs(int u, long rest, int t) {
		if (u == t) {
			return rest;
		}
		long flow = 0;
		for (int e = cur[u]; e > 0 && rest > 0; e = nxt[e]) {
			cur[u] = e;
			int v = to[e];
			int lim = limit[e];
			if (dis[u] + 1 == dis[v] && lim > 0) {
				long k = dfs(v, Math.min(rest, lim), t);
				flow += k;
				rest -= k;
				limit[e] -= k;
				limit[e ^ 1] += k;
			}
		}
		return flow;
	}

	public static long maxflow(int s, int t) {
		long ans = 0;
		bfs(s);
		while (dis[t] != n) {
			ans += dfs(s, INF, t);
			bfs(s);
		}
		return ans;
	}

	public static void main(String[] args) throws Exception {
		FastReader in = new FastReader(System.in);
		PrintWriter out = new PrintWriter(new OutputStreamWriter(System.out));
		// 奶牛数量为k，食物数量为f，饮料数量为d
		// 奶牛i的入点编号为i，出点编号为k + i
		// 食物i的节点编号为food + i
		// 饮料i的节点编号为drink + i
		int k = in.nextInt();
		int f = in.nextInt();
		int d = in.nextInt();
		int food = k << 1;
		int drink = food + f;
		n = k + k + f + d;
		int s = ++n;
		int t = ++n;
		cntg = 1;
		// 每种食物只有一份
		for (int i = 1; i <= f; i++) {
			addEdge(s, food + i, 1);
			addEdge(food + i, s, 0);
		}
		// 每种饮料只有一份
		for (int i = 1; i <= d; i++) {
			addEdge(drink + i, t, 1);
			addEdge(t, drink + i, 0);
		}
		for (int i = 1, fsiz, dsiz, u, v; i <= k; i++) {
			// 读入喜欢食物的数量和喜欢饮料的数量
			fsiz = in.nextInt();
			dsiz = in.nextInt();
			// 每头奶牛最多被满足一次，所以入点到出点的容量为1
			addEdge(i, k + i, 1);
			addEdge(k + i, i, 0);
			// 喜欢的食物连向奶牛的入点
			for (int j = 1; j <= fsiz; j++) {
				u = in.nextInt();
				addEdge(food + u, i, 1);
				addEdge(i, food + u, 0);
			}
			// 奶牛的出点连向喜欢的饮料
			for (int j = 1; j <= dsiz; j++) {
				v = in.nextInt();
				addEdge(k + i, drink + v, 1);
				addEdge(drink + v, k + i, 0);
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