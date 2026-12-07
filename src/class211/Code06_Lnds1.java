package class211;

// 最长不下降子序列问题，java版
// 给定长度为k的数组arr，下标1~k，打印以下三个问题的答案
// 1，求最长不下降子序列的长度x
// 2，每个位置最多使用一次，求最多能同时取出多少个长度为x的不同的不下降子序列
// 3，位置1和位置k可以被不同子序列重复使用，其他位置仍然最多使用一次，
//    求最多能同时取出多少个长度为x的不同的不下降子序列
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
	public static int INF = 1 << 30;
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

	// 第一问，特别简单的动态规划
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

	// 第二问，最佳转移指引建图，点的限制变成拆点边的限制，求解最大流即可
	public static int compute2(int x, int k, int s, int t) {
		for (int i = 1; i <= k; i++) {
			// 每个位置最多使用一次，通过拆点边进行设置
			addEdge(i, k + i, 1);
			addEdge(k + i, i, 0);
			// 源点连向起点的入点，没有容量限制
			if (dp[i] == 1) {
				addEdge(s, i, INF);
				addEdge(i, s, 0);
			}
			// 终点的出点连向汇点，没有容量限制
			if (dp[i] == x) {
				addEdge(k + i, t, INF);
				addEdge(t, k + i, 0);
			}
			// 之前位置的出点，连向当前位置的入点，没有容量限制
			for (int j = 1; j < i; j++) {
				if (arr[j] <= arr[i] && dp[j] + 1 == dp[i]) {
					addEdge(k + j, i, INF);
					addEdge(i, k + j, 0);
				}
			}
		}
		return (int) maxflow(s, t);
	}

	// 第三问
	// 保留第二问的残量网络，位置1和位置k不再有限制，所以拆点边增加容量
	// 再次调用maxflow得到新增流量，加上第二问的答案，得到第三问的答案
	// 但是特别注意一种情况，如果最大长度等于2，又有arr[1] <= arr[k]
	// 此时需要特别分析，不要让首尾多算答案
	public static int compute3(int ans1, int ans2, int k, int s, int t) {
		if (ans1 >= 3 || arr[1] > arr[k]) {
			// 如果最大长度 >= 3，那么答案也一定使用中间位置
			// 如果最大长度 == 2，并且 arr[1] > arr[k]，那么构成答案也要使用中间位置
			// 此时直接计算增量最大流即可，因为中间位置的限制，就是拆点边的容量，没有增加
			addEdge(1, k + 1, INF);
			addEdge(k + 1, 1, 0);
			addEdge(k, k + k, INF);
			addEdge(k + k, k, 0);
			return ans2 + maxflow(s, t);
		}
		// 特别注意的情况，最大长度 == 2，并且 arr[1] <= arr[k]
		// 任意中间位置i，如果有，arr[1] <= arr[i] <= arr[k]
		// 那么下标(1, i, k)就构成长度为3的子序列，所以每个中间数字，只有如下两种情况
		// 情况1，arr[i] < arr[1]时，取(i, k)构成答案，中间位置i就算用掉了
		// 情况2，arr[i] > arr[k]时，取(1, i)构成答案，中间位置i也算用掉了
		// 所有中间位置，能产生k-2个答案，此时每个中间位置，使用次数都已经用完
		// 因为最大长度 == 2，所以(1, k)这个答案也只能统计一次
		// 所以总答案数量为k - 1，不会有更多答案了
		return k - 1;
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
			ans3 = compute3(ans1, ans2, k, s, t);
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