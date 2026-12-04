package class211;

// 士兵旅行，java版
// 一共k个城市，m条双向道路，没有自环和重边，给定城市i初始士兵数a[i]
// 每名士兵可以留在原城市，也可以沿一条道路走到相邻城市，最多移动一次
// 希望移动结束后，每个城市i都恰好有b[i]个士兵，如果无解打印"NO"
// 如果有解打印"YES"，然后打印k * k的矩阵ans，代表任意一个合法方案
// ans[i][j]表示原来在城市i、最后在城市j的士兵数
// 1 <= k <= 100
// 0 <= m <= 200
// 0 <= a[i]、b[i] <= 100
// 测试链接 : https://www.luogu.com.cn/problem/CF546E
// 测试链接 : https://codeforces.com/problemset/problem/546/E
// 提交以下的code，提交时请把类名改成"Main"，可以通过所有测试用例

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;

public class Code01_SoldierTraveling1 {

	public static int MAXN = 501;
	public static int MAXM = 1001;
	public static int INF = 1 << 30;
	public static int n;

	public static int[] arr = new int[MAXN];
	public static int[][] ans = new int[MAXN][MAXN];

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

	public static void getAns(int k) {
		for (int source = 1; source <= k; source++) {
			for (int e = head[source]; e > 0; e = nxt[e]) {
				int v = to[e];
				int target = v - k;
				if (target >= 1 && target <= k) {
					// 如果条件成立，说明v是城市target移动后的状态节点
					// 反向边的剩余容量等于正向边的实际流量，即移动人数
					ans[source][target] = limit[e ^ 1];
				}
			}
		}
	}

	public static void main(String[] args) throws Exception {
		FastReader in = new FastReader(System.in);
		PrintWriter out = new PrintWriter(new OutputStreamWriter(System.out));
		int k = in.nextInt();
		int m = in.nextInt();
		// 城市i移动前的状态节点为i，移动后的状态节点为i + k
		n = k << 1;
		int s = ++n;
		int t = ++n;
		cntg = 1;
		int suma = 0;
		for (int i = 1; i <= k; i++) {
			arr[i] = in.nextInt();
			suma += arr[i];
			// 源点连向移动前，代表初始人数
			addEdge(s, i, arr[i]);
			addEdge(i, s, 0);
			// 移动前连向移动后，代表士兵不移动
			addEdge(i, i + k, arr[i]);
			addEdge(i + k, i, 0);
		}
		int sumb = 0;
		for (int i = 1, b; i <= k; i++) {
			b = in.nextInt();
			sumb += b;
			// 移动后连向汇点，代表最终目标
			addEdge(i + k, t, b);
			addEdge(t, i + k, 0);
		}
		for (int i = 1, u, v; i <= m; i++) {
			u = in.nextInt();
			v = in.nextInt();
			// 城市u移动前连向城市v移动后，代表士兵从u到v移动
			addEdge(u, v + k, arr[u]);
			addEdge(v + k, u, 0);
			// 城市v移动前连向城市u移动后，代表士兵从v到u移动
			addEdge(v, u + k, arr[v]);
			addEdge(u + k, v, 0);
		}
		// 源点到汇点每通过1的流量，代表某个城市的最终状态，成功获得了一个士兵
		if (suma != sumb || maxflow(s, t) != suma) {
			out.println("NO");
		} else {
			getAns(k);
			out.println("YES");
			for (int i = 1; i <= k; i++) {
				for (int j = 1; j <= k; j++) {
					out.print(ans[i][j] + " ");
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
