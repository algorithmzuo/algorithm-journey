package class120;

// 教父，迭代版
// 重心的第二种求解方式
// 以某个节点为根时，每棵子树的节点数不超过总节点数的一半，那么这个节点是重心
// 更新了测试链接，题意稍有改变，解题思路不变
// 视频讲的题目要求按照编号从小到大的顺序打印所有重心
// 新题目只需要打印任意一个重心的编号，但依然会求出所有重心
// 一共有n个节点，编号1~n，有n-1条边形成一棵树
// 求出所有重心，只打印一个重心编号
// 1 <= n <= 2 * 10^5
// 测试链接 : https://cses.fi/problemset/task/2079
// 提交文件执行，去掉开头包名，类名改为"Main"，文件名改为"Main.java"，可以通过所有测试用例

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.io.StreamTokenizer;
import java.util.Arrays;

public class Code02_Godfather2 {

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

	// dfs迭代版
	// 不会改，看讲解118，讲了怎么从递归版改成迭代版
	// ufe是为了实现迭代版而准备的栈
	public static int[][] ufe = new int[MAXN][3];

	public static int stackSize, u, f, e;

	public static void push(int u, int f, int e) {
		ufe[stackSize][0] = u;
		ufe[stackSize][1] = f;
		ufe[stackSize][2] = e;
		stackSize++;
	}

	public static void pop() {
		--stackSize;
		u = ufe[stackSize][0];
		f = ufe[stackSize][1];
		e = ufe[stackSize][2];
	}

	public static void dfs(int root) {
		stackSize = 0;
		push(root, 0, -1);
		while (stackSize > 0) {
			pop();
			if (e == -1) {
				e = head[u];
			} else {
				e = next[e];
			}
			if (e != 0) {
				// 模拟递归，先处理所有子树
				push(u, f, e);
				if (to[e] != f) {
					push(to[e], u, -1);
				}
			} else {
				// 所有子树处理完成，再整合信息
				size[u] = 1;
				maxsub[u] = 0;
				for (int ei = head[u], v; ei != 0; ei = next[ei]) {
					v = to[ei];
					if (v != f) {
						size[u] += size[v];
						maxsub[u] = Math.max(maxsub[u], size[v]);
					}
				}
				maxsub[u] = Math.max(maxsub[u], n - size[u]);
			}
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
		dfs(1);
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
