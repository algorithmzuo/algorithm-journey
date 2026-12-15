package class212;

// 最后的机会，java版
// 一共有p个左点、m个右点，左点编号1~p，右点编号1~m
// 给出每个左点选择右点的规则，格式如下
// 规则 0 k <k个编号> : 给出k个右点的编号，最多选择一个
// 规则 1 a b        : 右点编号在[a, b]范围内，最多选择一个
// 规则 2 a b c      : 要么一个也不选，要么a、b、c三个编号中选两个
// 题目保证，所有2型规则中出现的右点编号，一定没有重复
// 要求每个右点最多被选一次，求最多能选出多少右点，打印一种最优方案即可
// 第一行打印最多的右点数量，接下来每行打印，左点编号和选择的右点编号
// 如果某个左点选择了两个右点，那么分成两行打印即可
// 1 <= p、m <= 5 * 10^3    0型规则的编号数量总和 <= 10^5
// 测试链接 : https://www.luogu.com.cn/problem/CF1045A
// 测试链接 : https://codeforces.com/problemset/problem/1045/A
// 提交以下的code，提交时请把类名改成"Main"，可以通过所有测试用例

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;

public class Code09_LastChance1 {

	public static int MAXN = 20001;
	public static int MAXM = 300001;
	public static int INF = 1 << 30;
	public static int p, m, n;

	// 规则类型
	public static int[] op = new int[MAXN];

	public static int[] head = new int[MAXN];
	public static int[] nxt = new int[MAXM << 1];
	public static int[] to = new int[MAXM << 1];
	public static int[] limit = new int[MAXM << 1];
	public static int cntg;

	public static int[] dis = new int[MAXN];
	public static int[] que = new int[MAXN];
	public static int[] cur = new int[MAXN];

	// 线段树优化建图，只有入树
	public static int[] ls = new int[MAXN];
	public static int[] rs = new int[MAXN];
	public static int rootIn;

	public static int[] path = new int[MAXN];
	public static int pathLen;
	public static int pathFlow;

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
				int f = dfs(v, Math.min(rest, lim), t);
				flow += f;
				rest -= f;
				limit[e] -= f;
				limit[e ^ 1] += f;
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

	public static int buildIn(int l, int r) {
		int rt;
		if (l == r) {
			rt = l;
		} else {
			rt = ++n;
			int mid = (l + r) >> 1;
			ls[rt] = buildIn(l, mid);
			rs[rt] = buildIn(mid + 1, r);
			addEdge(rt, ls[rt], INF);
			addEdge(ls[rt], rt, 0);
			addEdge(rt, rs[rt], INF);
			addEdge(rs[rt], rt, 0);
		}
		return rt;
	}

	public static void xToRange(int jobx, int jobl, int jobr, int l, int r, int i) {
		if (jobl <= l && r <= jobr) {
			addEdge(jobx, i, INF);
			addEdge(i, jobx, 0);
		} else {
			int mid = (l + r) >> 1;
			if (jobl <= mid) {
				xToRange(jobx, jobl, jobr, l, mid, ls[i]);
			}
			if (jobr > mid) {
				xToRange(jobx, jobl, jobr, mid + 1, r, rs[i]);
			}
		}
	}

	// 如果允许2型左点最多选两个，那么整个网络的最大流就是原题答案的一个上界
	// 第一次只从源点连向2型左点，每条边的容量为2
	// 这些左点的候选集合互不相交，所以第一次最大流一定能让这些边全部满流
	// 然后从源点连向0型和1型左点，保留之前的残量网络，继续增广
	// 增广路径不会回到源点，所以每个2型左点仍然选中两个右点
	// 但是可以通过反向边调整具体选中了哪两个右点
	public static int compute(int s, int t) {
		int ans = maxflow(s, t);
		for (int i = 1; i <= p; i++) {
			if (op[i] != 2) {
				addEdge(s, m + i, 1);
				addEdge(m + i, s, 0);
			}
		}
		// 第二次调用maxflow，返回的是新增的流量
		ans += maxflow(s, t);
		// 此时达到整个网络的最大流，并且每个2型左点恰好选了两个，所以方案最优
		return ans;
	}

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

	public static void findPath(int u, int rest, int t) {
		if (u == t) {
			path[++pathLen] = u;
			pathFlow = rest;
			return;
		}
		for (int e = cur[u]; e > 0; e = nxt[e], cur[u] = e) {
			int v = to[e];
			int lim = limit[e];
			if (dis[u] + 1 == dis[v] && lim > 0) {
				findPath(v, Math.min(rest, lim), t);
				if (pathLen > 0) {
					path[++pathLen] = u;
					limit[e] -= pathFlow;
					return;
				}
			}
		}
	}

	public static void main(String[] args) throws Exception {
		FastReader in = new FastReader(System.in);
		PrintWriter out = new PrintWriter(new OutputStreamWriter(System.out));
		p = in.nextInt();
		m = in.nextInt();
		// 右点i的编号为i，右点是线段树的叶节点，左点i的编号为m + i
		n = m + p;
		int s = ++n;
		int t = ++n;
		cntg = 1;
		// 每个右点最多被选择一次
		for (int i = 1; i <= m; i++) {
			addEdge(i, t, 1);
			addEdge(t, i, 0);
		}
		rootIn = buildIn(1, m);
		for (int i = 1, l, r, k, a, b; i <= p; i++) {
			l = m + i;
			op[i] = in.nextInt();
			if (op[i] == 0) {
				k = in.nextInt();
				for (int j = 1; j <= k; j++) {
					r = in.nextInt();
					addEdge(l, r, 1);
					addEdge(r, l, 0);
				}
			} else if (op[i] == 1) {
				a = in.nextInt();
				b = in.nextInt();
				xToRange(l, a, b, 1, m, rootIn);
			} else {
				addEdge(s, l, 2);
				addEdge(l, s, 0);
				for (int j = 1; j <= 3; j++) {
					r = in.nextInt();
					addEdge(l, r, 1);
					addEdge(r, l, 0);
				}
			}
		}
		out.println(compute(s, t));
		rebuildGraph();
		bfs(s);
		while (dis[t] != n) {
			pathLen = 0;
			pathFlow = 0;
			findPath(s, INF, t);
			// 每条路径的最后一条边都是右点连向汇点的边，容量一定为1
			// 所以每次pathFlow一定为1，分解出的路径数量等于最大流
			// 每次得到的path，源点是path[pathLen]，汇点是path[1]
			// path[pathLen - 1]是左点，得到原始编号需要减去m
			// path[2]是右点，就是原始编号，其他节点一律忽略
			while (pathLen > 0) {
				out.println((path[pathLen - 1] - m) + " " + path[2]);
				pathLen = 0;
				pathFlow = 0;
				findPath(s, INF, t);
			}
			bfs(s);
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
