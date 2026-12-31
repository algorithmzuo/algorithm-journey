package class213;

// 圈地计划，C++版
// 土地划分成a行b列的区域，每个格子都要建成商业区或者工业区
// 每个格子的上下左右都算相邻格子，给定三个a行b列的矩阵A、B、C
// 对于格子(i, j)，建成商业区的收益为A[i][j]，建成工业区的收益为B[i][j]
// 如果有k个相邻的格子和当前格子的类型不同，当前格子获得k * C[i][j]的额外收益
// 打印能获得的最大收益总和
// 1 <= a, b <= 10
// 0 <= A[i][j]、B[i][j]、C[i][j] <= 1000
// 测试链接 : https://www.luogu.com.cn/problem/P1935
// 如下实现是C++的版本，C++版本和java版本逻辑完全一样
// 提交如下代码，可以通过所有测试用例

//#include <bits/stdc++.h>
//
//using namespace std;
//
//const int MAXN = 501;
//const int MAXM = 2001;
//int INF = 1 << 30;
//int a, b, n;
//
//int C[MAXN];
//
//int head[MAXN];
//int nxt[MAXM << 1];
//int to[MAXM << 1];
//int limit[MAXM << 1];
//int cntg;
//
//int dis[MAXN];
//int que[MAXN];
//int cur[MAXN];
//
//void addEdge(int u, int v, int w) {
//    nxt[++cntg] = head[u];
//    to[cntg] = v;
//    limit[cntg] = w;
//    head[u] = cntg;
//}
//
//void bfs(int s) {
//    for (int i = 1; i <= n; i++) {
//        dis[i] = n;
//        cur[i] = head[i];
//    }
//    dis[s] = 0;
//    int l = 1, r = 0;
//    que[++r] = s;
//    while (l <= r) {
//        int u = que[l++];
//        for (int e = head[u]; e > 0; e = nxt[e]) {
//            int v = to[e];
//            int lim = limit[e];
//            if (dis[v] == n && lim > 0) {
//                dis[v] = dis[u] + 1;
//                que[++r] = v;
//            }
//        }
//    }
//}
//
//int dfs(int u, int rest, int t) {
//    if (u == t) {
//        return rest;
//    }
//    int flow = 0;
//    for (int e = cur[u]; e > 0 && rest > 0; e = nxt[e]) {
//        cur[u] = e;
//        int v = to[e];
//        int lim = limit[e];
//        if (dis[u] + 1 == dis[v] && lim > 0) {
//            int k = dfs(v, min(rest, lim), t);
//            flow += k;
//            rest -= k;
//            limit[e] -= k;
//            limit[e ^ 1] += k;
//        }
//    }
//    return flow;
//}
//
//int maxflow(int s, int t) {
//    int flow = 0;
//    bfs(s);
//    while (dis[t] != n) {
//        flow += dfs(s, INF, t);
//        bfs(s);
//    }
//    return flow;
//}
//
//void link(int u, int v, int w, int s, int t) {
//    int x = ++n;
//    addEdge(s, x, w);
//    addEdge(x, s, 0);
//    addEdge(x, u, INF);
//    addEdge(u, x, 0);
//    addEdge(x, v, INF);
//    addEdge(v, x, 0);
//    int y = ++n;
//    addEdge(y, t, w);
//    addEdge(t, y, 0);
//    addEdge(u, y, INF);
//    addEdge(y, u, 0);
//    addEdge(v, y, INF);
//    addEdge(y, v, 0);
//}
//
//int main() {
//    ios::sync_with_stdio(false);
//    cin.tie(nullptr);
//    cin >> a >> b;
//    n = a * b;
//    int s = ++n;
//    int t = ++n;
//    cntg = 1;
//    int sum = 0;
//    for (int i = 1, u, w; i <= a; i++) {
//        for (int j = 1; j <= b; j++) {
//            u = (i - 1) * b + j;
//            cin >> w;
//            sum += w;
//            if (((i + j) & 1) == 0) {
//                addEdge(s, u, w);
//                addEdge(u, s, 0);
//            } else {
//                addEdge(u, t, w);
//                addEdge(t, u, 0);
//            }
//        }
//    }
//    for (int i = 1, u, w; i <= a; i++) {
//        for (int j = 1; j <= b; j++) {
//            u = (i - 1) * b + j;
//            cin >> w;
//            sum += w;
//            if (((i + j) & 1) == 0) {
//                addEdge(u, t, w);
//                addEdge(t, u, 0);
//            } else {
//                addEdge(s, u, w);
//                addEdge(u, s, 0);
//            }
//        }
//    }
//    for (int i = 1, u, v, w; i <= a; i++) {
//        for (int j = 1; j <= b; j++) {
//            u = (i - 1) * b + j;
//            cin >> C[u];
//            if (i > 1) {
//                v = u - b;
//                w = C[u] + C[v];
//                sum += 2 * w;
//                link(u, v, w, s, t);
//            }
//            if (j > 1) {
//                v = u - 1;
//                w = C[u] + C[v];
//                sum += 2 * w;
//                link(u, v, w, s, t);
//            }
//        }
//    }
//    cout << sum - maxflow(s, t) << '\n';
//    return 0;
//}