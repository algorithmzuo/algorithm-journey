package class212;

// 教育问题，java版
// 一共有n个点，m条有向边，没有自环和重边，每条边给定起点u、终点v、容量w
// 求从1号点到n号点的最大流，并且把最大流分解成若干条从1到n的路径
// 每条边上通过的流量不能超过容量，所有路径流量之和必须等于最大流
// 如果有多个合法方案，打印任意一个即可
// 第一行打印最大流数值，第二行打印分解出的路径数量p
// 接下来打印p行，每行先打印这条路径的流量、经过点的数量，再依次打印点的编号
// 2 <= n <= 200
// 0 <= m <= n * (n - 1)
// 1 <= w <= 10^9
// 测试链接 : https://codeforces.com/gym/106033/problem/E
// 提交以下的code，提交时请把类名改成"Main"，可以通过所有测试用例

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;

public class Code01_EducationalProblem1 {

	public static int MAXN = 201;
	public static int MAXM = 50001;
	public static long INF = 1L << 60;
	public static int n, m;

	public static int[] head = new int[MAXN];
	public static int[] nxt = new int[MAXM << 1];
	public static int[] to = new int[MAXM << 1];
	public static long[] limit = new long[MAXM << 1];
	public static int cntg;

	public static int[] dis = new int[MAXN];
	public static int[] que = new int[MAXN];
	public static int[] cur = new int[MAXN];

	// 分解最大流
	// 每条路径依次经过的节点、路径长度、路径流量
	public static int[] path = new int[MAXN];
	public static int pathLen;
	public static long pathFlow;

	// 分解最大流得到所有路径之后，才知道路径数量，所以最后统一打印
	public static int pathSiz;
	public static StringBuilder pathStr = new StringBuilder();

	public static void addEdge(int u, int v, long w) {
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
				long lim = limit[e];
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
			long lim = limit[e];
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

	// 清空原图的链式前向星，生成最大流构成的图
	// 原图正向边e的实际流量 = 反向边的剩余容量limit[e ^ 1]
	// 新图只保留有实际流量的正向边，limit表示尚未分解的流量
	// 因为每次读取原图的一对边，而新图最多写入一条边
	// 所以不会覆盖原图还未处理的边，这种复用是安全的
	public static void rebuildGraph() {
		for (int i = 1; i <= n; i++) {
			head[i] = 0;
		}
		int esiz = cntg;
		cntg = 1;
		for (int e = 2; e <= esiz; e += 2) {
			if (limit[e ^ 1] > 0) {
				addEdge(to[e ^ 1], to[e], limit[e ^ 1]);
			}
		}
	}

	// 当前节点u是路径的第i个节点，沿途边的流量最小值为f，汇点为t
	// 找到汇点时，路径的长度和流量确定，返回过程扣减沿途边的流量
	// 继续使用分层图，从上一层走向下一层，防止转圈，继续使用当前弧优化
	public static boolean findPath(int u, int i, long f, int t) {
		path[i] = u;
		if (u == t) {
			pathLen = i;
			pathFlow = f;
			return true;
		}
		for (int e = cur[u]; e > 0; e = nxt[e], cur[u] = e) {
			int v = to[e];
			long lim = limit[e];
			if (dis[u] + 1 == dis[v] && lim > 0 && findPath(v, i + 1, Math.min(f, lim), t)) {
				limit[e] -= pathFlow;
				return true;
			}
		}
		return false;
	}

	public static void main(String[] args) throws Exception {
		FastReader in = new FastReader(System.in);
		PrintWriter out = new PrintWriter(new OutputStreamWriter(System.out));
		n = in.nextInt();
		m = in.nextInt();
		int s = 1;
		int t = n;
		cntg = 1;
		for (int i = 1, u, v, w; i <= m; i++) {
			u = in.nextInt();
			v = in.nextInt();
			w = in.nextInt();
			addEdge(u, v, w);
			addEdge(v, u, 0);
		}
		out.println(maxflow(s, t));
		rebuildGraph();
		// 每次bfs都会重置当前弧，分解最大流依然使用当前弧优化
		bfs(s);
		while (dis[t] != n) {
			while (findPath(s, 1, INF, t)) {
				// 统计路径数量 + 拼接答案字符串，最后统一打印
				pathSiz++;
				pathStr.append(pathFlow).append(' ').append(pathLen);
				for (int j = 1; j <= pathLen; j++) {
					pathStr.append(' ').append(path[j]);
				}
				pathStr.append('\n');
			}
			bfs(s);
		}
		out.println(pathSiz);
		out.print(pathStr.toString());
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
