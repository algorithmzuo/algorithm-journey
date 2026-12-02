package class211;

// 秘密挤奶机，java版
// 一共有n个区域，m条双向道路，给定每条道路的两个端点和长度
// 两个区域之间可能有多条道路，每条道路都可以单独使用
// 你需要从1号区域走到n号区域，一共k次，每次返回都瞬移回到1号区域
// 所有的k次路线中，每条道路最多走一次，但同一个区域可以重复经过
// 一个方案的指标 = 走过的所有道路中，最长那条道路的长度
// 求最小的方案指标是多少，题目保证一定有解
// 2 <= n <= 200
// 1 <= m <= 40000
// 1 <= k <= 200
// 道路长度 <= 10^6
// 测试链接 : https://www.luogu.com.cn/problem/P1674
// 提交以下的code，提交时请把类名改成"Main"，可以通过所有测试用例

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.util.Arrays;

public class Code07_SecretMilkingMachine1 {

	public static int MAXN = 301;
	public static int MAXM = 100001;
	public static long INF = 1L << 60;
	public static int n, m, k;

	public static int[] a = new int[MAXM];
	public static int[] b = new int[MAXM];
	public static int[] len = new int[MAXM];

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

	// 只走长度<=x的道路，查看能否找到至少k条不共用道路的路线
	public static boolean check(int x) {
		Arrays.fill(head, 1, n + 1, 0);
		cntg = 1;
		for (int i = 1; i <= m; i++) {
			// 一条无向道路拆成两个容量为1的有向边，各配一条容量为0的反向边
			if (len[i] <= x) {
				addEdge(a[i], b[i], 1);
				addEdge(b[i], a[i], 0);
				addEdge(b[i], a[i], 1);
				addEdge(a[i], b[i], 0);
			}
		}
		return maxflow(1, n) >= k;
	}

	public static int compute() {
		int l = 0, r = 0, ans = -1;
		for (int i = 1; i <= m; i++) {
			r = Math.max(r, len[i]);
		}
		while (l <= r) {
			int mid = (l + r) >> 1;
			if (check(mid)) {
				ans = mid;
				r = mid - 1;
			} else {
				l = mid + 1;
			}
		}
		return ans;
	}

	public static void main(String[] args) throws Exception {
		FastReader in = new FastReader(System.in);
		PrintWriter out = new PrintWriter(new OutputStreamWriter(System.out));
		n = in.nextInt();
		m = in.nextInt();
		k = in.nextInt();
		for (int i = 1; i <= m; i++) {
			a[i] = in.nextInt();
			b[i] = in.nextInt();
			len[i] = in.nextInt();
		}
		out.println(compute());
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
