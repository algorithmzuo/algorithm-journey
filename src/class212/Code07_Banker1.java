package class212;

// 银行家，java版
// 一共有b个箱子，给定数组coin，coin[i]表示i号箱子的初始金币数
// 一共有k个客户，按编号从1到k依次到达，每个客户给定的数据如下
// 数据格式 siz <给出siz个箱子的编号> need
// 表示客户能使用的箱子数量，这些箱子的编号，这个客户的取款需求
// 客户能在这些箱子中取款，金币充足则取走need枚，不充足则取走全部剩余
// 每个客户离开前，可以在这些箱子之间任意分配剩余金币
// 求所有客户取走的金币总数最大是多少，题目保证答案不超过100000
// 1 <= b <= 2500    1 <= k <= 600    0 <= 初始金币数、取款需求 <= 10000 
// 测试链接 : https://www.luogu.com.cn/problem/P4638
// 提交以下的code，提交时请把类名改成"Main"，可以通过所有测试用例

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;

public class Code07_Banker1 {

	public static int MAXB = 3001;
	public static int MAXN = 701;
	public static int MAXM = 200001;
	public static int INF = 1 << 30;
	public static int n;

	public static int[] coin = new int[MAXB];

	// lastCustomer[i] = j，表示箱子i上次的客户是j
	public static int[] lastCustomer = new int[MAXB];
	// linked[i][j]，表示客户i向客户j是否已经连边
	public static boolean[][] linked = new boolean[MAXN][MAXN];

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
		int b = in.nextInt();
		int k = in.nextInt();
		n = k;
		int s = ++n;
		int t = ++n;
		cntg = 1;
		for (int i = 1; i <= b; i++) {
			coin[i] = in.nextInt();
		}
		for (int i = 1, siz, box, need, pre; i <= k; i++) {
			siz = in.nextInt();
			for (int j = 1; j <= siz; j++) {
				box = in.nextInt();
				pre = lastCustomer[box];
				if (pre == 0) {
					// 第一次使用这个箱子，初始金币都可以流入当前客户节点
					addEdge(s, i, coin[box]);
					addEdge(i, s, 0);
				} else if (!linked[pre][i]) {
					// 这个箱子之前有人使用，并且之前的客人和当前的客人没有连边
					// 上一位使用这个箱子的客户，可能把其他箱子的金币也移入了这个箱子
					linked[pre][i] = true;
					addEdge(pre, i, INF);
					addEdge(i, pre, 0);
				}
				// 当前客户成为最近一次使用这个箱子的人
				lastCustomer[box] = i;
			}
			// 连向汇点的边，容量根据当前客户的需求进行设置
			need = in.nextInt();
			addEdge(i, t, need);
			addEdge(t, i, 0);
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