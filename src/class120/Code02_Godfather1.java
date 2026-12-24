package class120;

// 教父，递归版
// 重心的第二种求解方式
// 以某个节点为根时，每棵子树的节点数不超过总节点数的一半，那么这个节点是重心
// 更新了测试链接，题意稍有改变，解题思路不变
// 视频讲的题目要求按照编号从小到大的顺序打印所有重心
// 新题目只需要打印任意一个重心的编号，但依然会求出所有重心
// 一共有n个节点，编号1~n，有n-1条边形成一棵树
// 求出所有重心，只打印一个重心编号
// 1 <= n <= 2 * 10^5
// 测试链接 : https://cses.fi/problemset/task/2079
// 提交文件执行，去掉开头包名，类名改为"Main"，文件名改为"Main.java"
// 递归版，C++的实现能通过，本题树的高度很大，java会爆栈
// java的迭代版实现可以通过，参考本节课Code02_Godfather2文件

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.io.StreamTokenizer;
import java.util.Arrays;

public class Code02_Godfather1 {

	public static int MAXN = 200001;
	public static int n;

	public static int[] head = new int[MAXN];
	public static int[] next = new int[MAXN << 1];
	public static int[] to = new int[MAXN << 1];
	public static int cnt;

	// 不考虑父方向，每棵子树的大小
	public static int[] size = new int[MAXN];

	// 所有方向的最大子树大小
	public static int[] maxsub = new int[MAXN];

	public static void build() {
		cnt = 1;
		Arrays.fill(head, 1, n + 1, 0);
	}

	public static void addEdge(int u, int v) {
		next[cnt] = head[u];
		to[cnt] = v;
		head[u] = cnt++;
	}

	public static void dfs(int u, int f) {
		// 先递归所有子树，就只做递归，不整合信息
		for (int e = head[u], v; e != 0; e = next[e]) {
			v = to[e];
			if (v != f) {
				dfs(v, u);
			}
		}
		// 所有递归都结束，再整合信息，这种写法比较容易改迭代
		size[u] = 1;
		maxsub[u] = 0;
		for (int e = head[u], v; e != 0; e = next[e]) {
			v = to[e];
			if (v != f) {
				size[u] += size[v];
				maxsub[u] = Math.max(maxsub[u], size[v]);
			}
		}
		maxsub[u] = Math.max(maxsub[u], n - size[u]);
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
		dfs(1, 0);
		// 找到所有重心，最多只有两个
		int m = 0;
		int[] centers = new int[2];
		for (int i = 1; i <= n; i++) {
			if (maxsub[i] <= n / 2) {
				centers[m++] = i;
			}
		}
		// 所有重心都找到了，新题目只打印一个重心
		out.println(centers[0]);
		out.flush();
		out.close();
		br.close();
	}

}
