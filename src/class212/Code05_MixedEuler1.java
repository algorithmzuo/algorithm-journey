package class212;

// 混合图的欧拉回路，java版
// 一共有p个点、m条边，题目保证，如果忽略边的方向，图是连通的
// 每条边的格式 a b op，含义如下
// 如果op为D，表示方向从a到b，如果op为U，表示允许方向任选一个
// 求解能否给所有无向边定向，使得图中存在欧拉回路
// 欧拉回路是从某个点出发，每条边恰好经过一次，最后回到出发点
// 如果无解，打印 "No euler circuit exist"
// 如果有解，打印任意一条欧拉回路，一共m+1个点，首尾都是起点
// 题目可能包含多组测试数据，每个答案之间打印空行
// 1 <= 测试组数 <= 20    1 <= p <= 100    1 <= m <= 500
// 测试链接 : https://www.luogu.com.cn/problem/UVA10735
// 测试链接 : https://onlinejudge.org/index.php?option=com_onlinejudge&Itemid=8&category=19&page=show_problem&problem=1676
// 提交以下的code，提交时请把类名改成"Main"，可以通过所有测试用例

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;

public class Code05_MixedEuler1 {

	public static int MAXN = 201;
	public static int MAXM = 1001;
	public static int INF = 1 << 30;
	public static int p, m, n;

	public static int[] a = new int[MAXM];
	public static int[] b = new int[MAXM];
	public static char[] op = new char[MAXM];

	// 节点的出度和入度
	public static int[] outDeg = new int[MAXN];
	public static int[] inDeg = new int[MAXN];

	// 如果eid[i] == 0，说明第i条边是有向边
	// 否则第i条边是无向边，eid[i]是该边在图中的正向边编号
	public static int[] eid = new int[MAXM];

	// 欧拉回路
	public static int[] path = new int[MAXM];
	public static int cntp;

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
		int ans = 0;
		bfs(s);
		while (dis[t] != n) {
			ans += dfs(s, INF, t);
			bfs(s);
		}
		return ans;
	}

	public static void buildGraph() {
		for (int i = 1; i <= n; i++) {
			head[i] = outDeg[i] = inDeg[i] = 0;
		}
		for (int i = 1, u, v; i <= m; i++) {
			u = a[i];
			v = b[i];
			outDeg[u]++;
			inDeg[v]++;
			if (op[i] == 'D') {
				eid[i] = 0;
			} else {
				// 每条无向边最多反转一次
				addEdge(u, v, 1);
				eid[i] = cntg;
				addEdge(v, u, 0);
			}
		}
	}

	// 题目已经保证，如果忽略边的方向，图是连通的
	// 在此前提下，如果每个点的出度等于入度，可以推出有向图是强连通的，课上已经证明
	// 有向图是强连通的 + 每个点的出度等于入度，可以推出有向图存在欧拉回路
	// 所以关键就是，能否让每个点的出度等于入度
	// 所有无向边先按照输入顺序随意定向
	// 定义，点的diff = 点的出度 - 点的入度
	// 如果反转初始方向为u -> v的无向边，那么u的diff减少2，v的diff增加2
	// 所以如果存在某点的diff是奇数，一定无解
	// 如果所有点的diff都是偶数，那么每个点的w = diff / 2
	// 此时反转一条边，相当于沿初始方向发送1单位流量
	public static boolean check(int s, int t) {
		int diff, w;
		int sum = 0;
		for (int i = 1; i <= p; i++) {
			diff = outDeg[i] - inDeg[i];
			if (diff == 0) {
				continue;
			}
			if ((diff & 1) != 0) {
				return false;
			}
			w = diff / 2;
			if (diff > 0) {
				// 需要净流出
				addEdge(s, i, w);
				addEdge(i, s, 0);
				sum += w;
			} else {
				// 需要净流入
				addEdge(i, t, -w);
				addEdge(t, i, 0);
			}
		}
		// 所有点的diff累加和一定为0
		// 所以源点所有出边的容量之和，等于汇点所有入边的容量之和，都是sum
		// 如果最大流 == sum，说明每个点需要的净流出或者净流入都能满足
		return maxflow(s, t) == sum;
	}

	// 根据最大流恢复每条边的方向，重新建立有向图
	public static void rebuildGraph() {
		// 清空head数组，但是不要清空cntg
		// 重新建图，新加的边继续往后分配编号即可
		// 因为需要之前边的limit信息来判断是否反转
		for (int i = 1; i <= n; i++) {
			head[i] = 0;
		}
		for (int i = 1, u, v, e; i <= m; i++) {
			u = a[i];
			v = b[i];
			e = eid[i];
			// 如果是无向边，又有实际流量，说明需要反转
			if (e > 0 && limit[e ^ 1] > 0) {
				addEdge(v, u, 0);
			} else {
				addEdge(u, v, 0);
			}
		}
		// 设置当前弧
		for (int i = 1; i <= n; i++) {
			cur[i] = head[i];
		}
	}

	public static void euler(int u) {
		for (int e = cur[u]; e > 0; e = cur[u]) {
			cur[u] = nxt[e];
			euler(to[e]);
		}
		path[++cntp] = u;
	}

	public static boolean compute() {
		n = p;
		int s = ++n;
		int t = ++n;
		cntg = 1;
		buildGraph();
		if (!check(s, t)) {
			return false;
		}
		rebuildGraph();
		cntp = 0;
		euler(1);
		return cntp == m + 1;
	}

	public static void main(String[] args) throws Exception {
		FastReader in = new FastReader(System.in);
		PrintWriter out = new PrintWriter(new OutputStreamWriter(System.out));
		int test = in.nextInt();
		for (int c = 1; c <= test; c++) {
			p = in.nextInt();
			m = in.nextInt();
			for (int i = 1; i <= m; i++) {
				a[i] = in.nextInt();
				b[i] = in.nextInt();
				op[i] = in.nextChar();
			}
			if (compute()) {
				for (int i = cntp; i >= 1; i--) {
					out.print(path[i] + " ");
				}
				out.println();
			} else {
				out.println("No euler circuit exist");
			}
			out.println();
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

		char nextChar() throws IOException {
			int c;
			do {
				c = readByte();
			} while (c <= ' ' && c != -1);
			return (char) c;
		}

	}

}
