package class211;

// 试题库，java版
// 一共k种题型，q道题目，希望出一份试卷，具体要求如下
// 1，每种题型都要恰好选够给定的题目数量
// 2，每道题目给定所属的题目类型，可能属于一种或多种题型
// 3，每道题目如果选用，在试卷中不能重复出现，并且只计入一种题型
// 如果无解打印"No Solution!"，如果有解，输出k行
// 第i行的打印为 "i: <打印题型i的题目编号，编号之间用空格分隔>"
// 如果有多个满足要求的方案，只要输出一个方案
// 2 <= k <= 20
// k <= q <= 1000
// 测试链接 : https://www.luogu.com.cn/problem/P2763
// 提交以下的code，提交时请把类名改成"Main"，可以通过所有测试用例

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;

public class Code02_QuestionBank1 {

	public static int MAXN = 2001;
	public static int MAXM = 30001;
	public static int INF = 1 << 30;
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
		int k = in.nextInt();
		int q = in.nextInt();
		// 题型i的节点编号为i，题目i的节点编号为i + k
		n = k + q;
		int s = ++n;
		int t = ++n;
		cntg = 1;
		int sum = 0;
		for (int i = 1, need; i <= k; i++) {
			need = in.nextInt();
			sum += need;
			// 源点连向题型，容量need，表示该题型的题目数量最大为need
			addEdge(s, i, need);
			addEdge(i, s, 0);
		}
		for (int i = 1, p; i <= q; i++) {
			// 每道题目最多选用一次，所以题目节点到汇点的容量为1
			addEdge(i + k, t, 1);
			addEdge(t, i + k, 0);
			// 第i道题目属于p种题型
			p = in.nextInt();
			for (int j = 1, u; j <= p; j++) {
				u = in.nextInt();
				// 题型u连向题目i，表示题目i计入题型u
				addEdge(u, i + k, 1);
				addEdge(i + k, u, 0);
			}
		}
		// 最大流达到总需求，说明每种题型都恰好选够
		if (maxflow(s, t) != sum) {
			out.println("No Solution!");
		} else {
			for (int i = 1; i <= k; i++) {
				out.print(i + ": ");
				for (int e = head[i]; e > 0; e = nxt[e]) {
					int v = to[e];
					int problem = v - k;
					// 题号范围合法，反向边剩余容量 > 0，说明这道题计入了题型i
					if (problem >= 1 && problem <= q && limit[e ^ 1] > 0) {
						out.print(problem + " ");
					}
				}
				out.println();
			}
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
