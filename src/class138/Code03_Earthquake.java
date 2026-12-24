package class138;

// 最优比率生成树，来自洛谷的测试
// 这是附加题，课上没有讲，做法很相似，看注释就能理解
// 一共有n个牧场，编号1~n，有m条可以修建的无向道路
// 每条道路格式 u、v、c、t，表示端点u和v，修建成本c，施工时间t
// 可能有重边，保证可以把所有牧场连通，一旦所有牧场连通，能获得报酬f
// 希望让 (f - 总成本) / 总时间 尽量大，打印这个尽量大的值
// 结果保留小数点后4位，如果无法盈利，打印 0.0000
// 2 <= n <= 400
// 1 <= m <= 10000
// 1 <= f、c、t <= 2 * 10^9
// 测试链接 : https://www.luogu.com.cn/problem/P4951
// 提交以下的code，提交时请把类名改成"Main"，可以通过所有测试用例

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;

public class Code03_Earthquake {

	public static int MAXN = 501;
	public static int MAXM = 10001;
	public static double INF = 1e30;
	public static int n, m, f;

	public static int[] u = new int[MAXM];
	public static int[] v = new int[MAXM];
	public static int[] c = new int[MAXM];
	public static int[] t = new int[MAXM];

	public static double[][] mat = new double[MAXN][MAXN];
	public static boolean[] vis = new boolean[MAXN];
	public static double[] val = new double[MAXN];

	// 根据题意，希望让 (f - 总成本) / 总时间 尽量大
	// 假设比值至少达到x，那么要求，(f - 总成本) / 总时间 >= x
	// x * 总时间 + 总成本 <= f
	// 所以每条道路的权值 = x * 时间 + 成本，因为 x >= 0，所有边权都是正数
	// 所以保证所有点连通的最小权值和，就是最小生成树的权值和
	// 最小权值和 <= f，说明比值达标，继续右侧二分，否则左侧二分
	public static double prim(double x) {
		// 初始化邻接矩阵，任意两点之间的边权都为无穷大
		for (int i = 1; i <= n; i++) {
			for (int j = 1; j <= n; j++) {
				mat[i][j] = INF;
			}
		}
		// 可能有重边，只保留最小边权
		for (int i = 1, a, b; i <= m; i++) {
			a = u[i];
			b = v[i];
			double w = x * t[i] + c[i];
			if (w < mat[a][b]) {
				mat[a][b] = mat[b][a] = w;
			}
		}
		// val[i]表示已选点集中的点，连向未选点i的所有边中的最小权值
		for (int i = 1; i <= n; i++) {
			vis[i] = false;
			val[i] = mat[1][i];
		}
		// 以下为prim算法
		// 从1号点出发，一共n-1轮，每轮解锁一个点
		vis[1] = true;
		double sum = 0;
		for (int k = 1; k <= n - 1; k++) {
			double minDist = INF;
			int next = 0;
			for (int i = 1; i <= n; i++) {
				if (!vis[i] && val[i] < minDist) {
					minDist = val[i];
					next = i;
				}
			}
			// 根据最小边权，找到当前这一轮的解锁点next
			sum += minDist;
			vis[next] = true;
			// 新的解锁点，已经加入已选点集，更新val数组
			for (int i = 1; i <= n; i++) {
				if (!vis[i] && val[i] > mat[next][i]) {
					val[i] = mat[next][i];
				}
			}
		}
		return sum;
	}

	public static void main(String[] args) throws IOException {
		FastReader in = new FastReader(System.in);
		PrintWriter out = new PrintWriter(new OutputStreamWriter(System.out));
		n = in.nextInt();
		m = in.nextInt();
		f = in.nextInt();
		for (int i = 1; i <= m; i++) {
			u[i] = in.nextInt();
			v[i] = in.nextInt();
			c[i] = in.nextInt();
			t[i] = in.nextInt();
		}
		double l = 0, r = f, x;
		// 二分进行60次，足够达到题目要求的精度
		// 二分完成后，l就是答案
		for (int i = 1; i <= 60; i++) {
			x = (l + r) / 2;
			if (prim(x) <= f) {
				l = x;
			} else {
				r = x;
			}
		}
		out.printf("%.4f\n", l);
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
