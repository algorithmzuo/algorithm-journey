package class140;

// 机器人的移动区域
// 更新了测试链接，题意稍有改变，解题思路不变
// 视频讲的题目是给出每次移动的位移，新题目是给出每个顶点的坐标
// 二维平面中，横纵坐标都是整数的点叫格点
// 一个简单多边形有n个顶点，每个顶点都是格点
// 按照顺时针或者逆时针的顺序，给定每个顶点的坐标
// 相邻顶点之间有一条边，最后一个顶点和第一个顶点之间也有一条边
// 多边形的边不会交叉，打印多边形内部的格点数、边界上的格点数
// 3 <= n <= 10^5
// -10^9 <= 坐标值 <= 10^9
// 测试链接 : https://cses.fi/problemset/task/2193
// 提交文件执行，去掉开头包名，类名改为"Main"，文件名改为"Main.java"，可以通过所有测试用例

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;

public class Code04_Area {

	public static long gcd(long a, long b) {
		return b == 0 ? a : gcd(b, a % b);
	}

	public static void main(String[] args) throws IOException {
		FastReader in = new FastReader(System.in);
		PrintWriter out = new PrintWriter(new OutputStreamWriter(System.out));
		int n = in.nextInt();
		// 第一个顶点的坐标
		long firstx = in.nextInt();
		long firsty = in.nextInt();
		long area = 0;
		long edges = 0;
		long x = firstx, y = firsty, nx, ny;
		for (int i = 1; i <= n; i++) {
			if (i < n) {
				// 第i+1个顶点的坐标
				nx = in.nextInt();
				ny = in.nextInt();
			} else {
				// 最后一个顶点和第一个顶点之间有一条边
				nx = firstx;
				ny = firsty;
			}
			// 题目3的重要结论
			// 注意！视频讲的题目是直接给出坐标差值，这里是给出坐标，差值自己算
			edges += gcd(Math.abs(nx - x), Math.abs(ny - y));
			// 鞋带公式
			area += x * ny - nx * y;
			x = nx;
			y = ny;
		}
		// 顺时针为负，逆时针为正，取绝对值后得到多边形面积的两倍
		area = Math.abs(area);
		// 鞋带公式最后要/2
		area /= 2;
		// pick定理
		// 多边形面积 = 边界上格点数/2 + 内部格点数 - 1
		// 内部格点数 = 多边形面积 - 边界上格点数/2 + 1
		long inners = area - edges / 2 + 1;
		out.println(inners + " " + edges);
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
