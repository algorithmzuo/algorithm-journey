package class211;

// 最长不下降子序列问题，java版
// 给定长度为k的正整数序列arr，下标从1开始，依次打印三个答案
// 1，求最长不下降子序列的长度x
// 2，每个位置最多使用一次，求最多能同时取出多少个长度为x的不同不下降子序列
// 3，位置1和位置k可以被不同子序列重复使用，其他位置仍然最多使用一次，
//    求最多能同时取出多少个长度为x的不同不下降子序列
// 两个子序列只要有一个所选的下标不同，就算不同的子序列
// 1 <= k <= 500
// 测试链接 : https://www.luogu.com.cn/problem/P2766
// 提交以下的code，提交时请把类名改成"Main"，可以通过所有测试用例

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;

public class Code06_Lnds1 {

	public static int MAXK = 501;
	public static int MAXN = 2001;
	public static int MAXM = 100001;
	public static long INF = 1L << 60;
	public static int n;

	public static int[] arr = new int[MAXK];
	public static int[] dp = new int[MAXK];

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

	// 第一问
	public static int compute1(int k) {
		int ans = 0;
		for (int i = 1; i <= k; i++) {
			dp[i] = 1;
			for (int j = 1; j < i; j++) {
				if (arr[j] <= arr[i]) {
					dp[i] = Math.max(dp[i], dp[j] + 1);
				}
			}
			ans = Math.max(ans, dp[i]);
		}
		return ans;
	}

	// 第二问
	public static int compute2(int x, int k, int s, int t) {
		for (int i = 1; i <= k; i++) {
			// 每个位置最多使用一次
			addEdge(i, k + i, 1);
			addEdge(k + i, i, 0);
			// 起止边的容量给k，位置的使用次数统一由拆点边限制
			if (dp[i] == 1) {
				addEdge(s, i, k);
				addEdge(i, s, 0);
			}
			if (dp[i] == x) {
				addEdge(k + i, t, k);
				addEdge(t, k + i, 0);
			}
			// 从上一层的位置j接到当前位置i，保留所有可能的最优转移
			for (int j = 1; j < i; j++) {
				if (arr[j] <= arr[i] && dp[j] + 1 == dp[i]) {
					addEdge(k + j, i, 1);
					addEdge(i, k + j, 0);
				}
			}
		}
		return (int) maxflow(s, t);
	}

	// 第三问
	// 原有容量1的基础上，首尾位置各增加k-1的容量，保留第二问的残量网络，转移边的容量仍为1
	// 再次调用maxflow得到新增流量，要加上第二问已经得到的答案，才是第三问的答案
	public static int compute3(int ans2, int k, int s, int t) {
		addEdge(1, k + 1, k - 1);
		addEdge(k + 1, 1, 0);
		addEdge(k, k + k, k - 1);
		addEdge(k + k, k, 0);
		return (int) maxflow(s, t) + ans2;
	}

	public static void main(String[] args) throws Exception {
		FastReader in = new FastReader(System.in);
		PrintWriter out = new PrintWriter(new OutputStreamWriter(System.out));
		int k = in.nextInt();
		for (int i = 1; i <= k; i++) {
			arr[i] = in.nextInt();
		}
		int ans1, ans2, ans3;
		ans1 = compute1(k);
		if (ans1 == 1) {
			ans2 = ans3 = k;
		} else {
			n = k << 1;
			int s = ++n;
			int t = ++n;
			cntg = 1;
			ans2 = compute2(ans1, k, s, t);
			ans3 = compute3(ans2, k, s, t);
		}
		out.println(ans1);
		out.println(ans2);
		out.println(ans3);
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