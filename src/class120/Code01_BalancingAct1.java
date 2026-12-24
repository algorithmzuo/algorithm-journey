package class120;

// 平衡行为，递归版
// 重心的第一种求解方式
// 以某个节点为根时，最大子树的节点数最少，那么这个节点是重心
// 更新了测试链接，题意稍有改变，解题思路不变
// 视频讲的题目要求打印，编号最小的重心、重心点最大子树的节点数
// 新题目只需要打印一个重心的编号，但依然会求出两个信息
// 一共有n个节点，编号1~n，有n-1条边形成一棵树
// 求出编号最小的重心、重心点最大子树的节点数，只打印一个重心编号
// 1 <= n <= 2 * 10^5
// 测试链接 : https://cses.fi/problemset/task/2079
// 提交文件执行，去掉开头包名，类名改为"Main"，文件名改为"Main.java"
// 递归版，C++的实现能通过，本题树的高度很大，java会爆栈
// java的迭代版实现可以通过，参考本节课Code01_BalancingAct2文件

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.io.StreamTokenizer;
import java.util.Arrays;

public class Code01_BalancingAct1 {

	public static int MAXN = 200001;
	public static int n;

	public static int[] head = new int[MAXN];
	public static int[] next = new int[MAXN << 1];
	public static int[] to = new int[MAXN << 1];
	public static int cnt;

	// 统计每棵子树的大小
	public static int[] size = new int[MAXN];

	// 记录重心，如果不止一个重心，记录编号较小的重心
	public static int center;

	// 记录重心点最大子树的节点数
	public static int best;

	public static void build() {
		cnt = 1;
		Arrays.fill(head, 1, n + 1, 0);
		best = Integer.MAX_VALUE;
	}

	public static void addEdge(int u, int v) {
		next[cnt] = head[u];
		to[cnt] = v;
		head[u] = cnt++;
	}

	// 当前来到u节点，父亲节点是f
	public static void dfs(int u, int f) {
		// 先递归所有子树，就只做递归，不整合信息
		for (int e = head[u], v; e != 0; e = next[e]) {
			v = to[e];
			if (v != f) {
				dfs(v, u);
			}
		}
		// 所有递归都结束，再整合信息，这种写法比较容易改迭代
		// 当前节点u为根，求最大的子树有多少节点
		size[u] = 1;
		int maxsub = 0;
		for (int e = head[u], v; e != 0; e = next[e]) {
			v = to[e];
			if (v != f) {
				size[u] += size[v];
				maxsub = Math.max(maxsub, size[v]);
			}
		}
		// 父方向的子树大小为 n - size[u]，也要参与比较
		maxsub = Math.max(maxsub, n - size[u]);
		// 找到编号最小的重心、重心点最大子树的节点数
		if (maxsub < best || (maxsub == best && u < center)) {
			best = maxsub;
			center = u;
		}
	}

	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StreamTokenizer in = new StreamTokenizer(br);
		PrintWriter out = new PrintWriter(new OutputStreamWriter(System.out));
		in.nextToken();
		n = (int) in.nval;
		build();
		for (int i = 1, u, v; i < n; i++) {
			in.nextToken();
			u = (int) in.nval;
			in.nextToken();
			v = (int) in.nval;
			addEdge(u, v);
			addEdge(v, u);
		}
		// 依然找到，编号最小的重心、重心点最大子树的节点数
		dfs(1, 0);
		// 新题目只需要打印一个重心的编号
		out.println(center);
		out.flush();
		out.close();
		br.close();
	}

}
