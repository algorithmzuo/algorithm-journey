package class213;

// 圈地计划，java版
// 土地划分成a行b列的区域，每个格子都要建成商业区或者工业区
// 每个格子的上下左右都算相邻格子，给定三个a行b列的矩阵A、B、C
// 对于格子(i, j)，建成商业区的收益为A[i][j]，建成工业区的收益为B[i][j]
// 如果有k个相邻的格子和当前格子的类型不同，当前格子获得k * C[i][j]的额外收益
// 打印能获得的最大收益总和
// 1 <= a, b <= 10
// 0 <= A[i][j]、B[i][j]、C[i][j] <= 1000
// 测试链接 : https://www.luogu.com.cn/problem/P1935
// 提交以下的code，提交时请把类名改成"Main"，可以通过所有测试用例

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;

public class Code09_LandPlan1 {

	public static int MAXN = 201;
	public static int MAXM = 1001;
	public static int INF = 1 << 30;
	public static int a, b, n;

	public static int[] C = new int[MAXN];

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
		a = in.nextInt();
		b = in.nextInt();
		n = a * b;
		int s = ++n;
		int t = ++n;
		cntg = 1;
		int sum = 0;
		// i + j为偶数的格子为偶数组，i + j为奇数的格子为奇数组
		// 按照以上的分组策略，相邻的格子一定属于不同的组
		// 偶数组的格子在源点阵营表示商业区，在汇点阵营表示工业区
		// 奇数组的格子在源点阵营表示工业区，在汇点阵营表示商业区
		// 如果相邻的格子在同一阵营，那么建造的类型一定不同
		// 第一个矩阵，每个格子建成商业区的收益
		for (int i = 1, u, w; i <= a; i++) {
			for (int j = 1; j <= b; j++) {
				u = (i - 1) * b + j;
				w = in.nextInt();
				sum += w;
				if (((i + j) & 1) == 0) {
					addEdge(s, u, w);
					addEdge(u, s, 0);
				} else {
					addEdge(u, t, w);
					addEdge(t, u, 0);
				}
			}
		}
		// 第二个矩阵，每个格子建成工业区的收益
		for (int i = 1, u, w; i <= a; i++) {
			for (int j = 1; j <= b; j++) {
				u = (i - 1) * b + j;
				w = in.nextInt();
				sum += w;
				if (((i + j) & 1) == 0) {
					addEdge(u, t, w);
					addEdge(t, u, 0);
				} else {
					addEdge(s, u, w);
					addEdge(u, s, 0);
				}
			}
		}
		// 第三个矩阵，读入每个格子的C值，计算每对相邻格子的额外收益
		// 如果相邻格子u和v的建造类型不同，u获得C[u]，v获得C[v]
		// 所以这对相邻格子获得的额外收益为w = C[u] + C[v]
		// 两个方向都建容量为w的有向边
		// 如果相邻格子属于不同阵营，说明实际建造类型相同
		// 此时只有源点阵营到汇点阵营的边计入割，恰好损失w
		// 只枚举上方和左侧的格子，每对相邻格子只处理一次
		for (int i = 1, u, v, w; i <= a; i++) {
			for (int j = 1; j <= b; j++) {
				u = (i - 1) * b + j;
				C[u] = in.nextInt();
				if (i > 1) {
					v = u - b;
					w = C[u] + C[v];
					sum += w;
					addEdge(u, v, w);
					addEdge(v, u, 0);
					addEdge(v, u, w);
					addEdge(u, v, 0);
				}
				if (j > 1) {
					v = u - 1;
					w = C[u] + C[v];
					sum += w;
					addEdge(u, v, w);
					addEdge(v, u, 0);
					addEdge(v, u, w);
					addEdge(u, v, 0);
				}
			}
		}
		// 所有收益之和 - 最小割(最小损失) = 能获得的最大收益总和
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
