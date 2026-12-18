package class212;

// 最后的机会，java版
// 一共有p个左点、m个右点，给出每个左点选择右点的规则，格式如下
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

	// 线段树优化建图，只需要入树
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

	// 题目追求选中的右点尽量多，无所谓哪个左点选中了当前右点
	// 所有2型左点的候选集合互不相交，所以强制满足一个原本没选的2型左点
	// 最多抢走两个0型或1型左点的选择，自己又能选中两个右点，答案不会变差
	// 所以可以优先满足所有2型左点，但是不能固定具体选择
	// 第一次跑最大流，源点只连向2型左点，每条边的容量为2
	// 因为这些左点的候选集合互不相交，所以这些边一定全部满流
	// 第二次跑最大流，源点再连向0型和1型左点，保留之前的残量网络，继续增广
	// 因为增广路不会回到源点，所以源点连向2型左点的边不会退流
	// 如果0型或1型左点抢走了某个2型左点已经选中的右点
	// 那么这个2型左点必然换了其他候选右点，始终保持两个选择
	// 当不存在新的增广路时，说明无论如何调整，都无法选中更多右点
	// 此时既达到了最大流，又满足了原题的所有限制，所以方案最优
	public static int compute(int s, int t) {
		for (int i = 1; i <= p; i++) {
			if (op[i] == 2) {
				addEdge(s, m + i, 2);
				addEdge(m + i, s, 0);
			}
		}
		int ans = maxflow(s, t);
		for (int i = 1; i <= p; i++) {
			if (op[i] != 2) {
				addEdge(s, m + i, 1);
				addEdge(m + i, s, 0);
			}
		}
		ans += maxflow(s, t);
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

	public static boolean findPath(int u, int i, int f, int t) {
		path[i] = u;
		if (u == t) {
			pathLen = i;
			pathFlow = f;
			return true;
		}
		for (int e = cur[u]; e > 0; e = nxt[e], cur[u] = e) {
			int v = to[e];
			int lim = limit[e];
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
			while (findPath(s, 1, INF, t)) {
				// 每次pathFlow都是1，分解的路径数量等于最大流
				// path[1]是源点，path[2]是左点
				// path[pathLen - 1]是右点，path[pathLen]是汇点
				// 原始左点编号 = path[2] - m
				// 原始右点编号 = path[pathLen - 1]
				out.println((path[2] - m) + " " + path[pathLen - 1]);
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
