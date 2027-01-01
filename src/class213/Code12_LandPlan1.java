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

public class Code12_LandPlan1 {

	public static int MAXN = 501;
	public static int MAXM = 2001;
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

	// u和v相邻
	// 如果u和v不都在源点阵营，损失w的收益
	// 如果u和v不都在汇点阵营，损失w的收益
	public static void link(int u, int v, int w, int s, int t) {
		int x = ++n;
		addEdge(s, x, w);
		addEdge(x, s, 0);
		addEdge(x, u, INF);
		addEdge(u, x, 0);
		addEdge(x, v, INF);
		addEdge(v, x, 0);
		int y = ++n;
		addEdge(y, t, w);
		addEdge(t, y, 0);
		addEdge(u, y, INF);
		addEdge(y, u, 0);
		addEdge(v, y, INF);
		addEdge(y, v, 0);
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
		// 按照这种分组策略，相邻的格子一定属于不同的组
		// 偶数组的格子在源点阵营表示商业区，在汇点阵营表示工业区
		// 奇数组的格子在源点阵营表示工业区，在汇点阵营表示商业区
		// 如果相邻的格子在相同阵营，那么建造类型不同
		// 如果相邻的格子在不同阵营，那么建造类型相同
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
		// 所以这对相邻格子获得的额外收益为 w = C[u] + C[v]
		// u和v同在源点阵营 或者 同在汇点阵营，都表示建造类型不同，都有收益w
		// 两份收益先都算上，实际情况不可能都获得，跑最小割确定损失多少
		// 如果属于相同阵营，损失一份w，最终获得一份w
		// 如果属于不同阵营，损失两份w，最终获得0
		// 只需枚举上方和左侧的格子，这样每对相邻格子都会处理一次
		for (int i = 1, u, v, w; i <= a; i++) {
			for (int j = 1; j <= b; j++) {
				u = (i - 1) * b + j;
				C[u] = in.nextInt();
				if (i > 1) {
					v = u - b;
					w = C[u] + C[v];
					sum += 2 * w;
					link(u, v, w, s, t);
				}
				if (j > 1) {
					v = u - 1;
					w = C[u] + C[v];
					sum += 2 * w;
					link(u, v, w, s, t);
				}
			}
		}
		// 收益上限 - 最小损失 = 最大收益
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
