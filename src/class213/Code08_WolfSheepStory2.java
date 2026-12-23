package class213;

// 狼和羊的故事，C++版
// 给定a行b列的矩阵，1表示狼的格子，2表示羊的格子，0表示空地
// 矩阵外围已经修好了篱笆，格子之间上下左右相邻
// 如果把两个相邻格子的公共边变成篱笆，代价为1，该边就不能直接穿过了
// 希望从任意狼的格子出发，都无法到达任何羊的格子
// 打印修建篱笆的最小总代价
// 1 <= a, b <= 100
// 测试链接 : https://www.luogu.com.cn/problem/P2598
// 如下实现是C++的版本，C++版本和java版本逻辑完全一样
// 提交如下代码，可以通过所有测试用例

//#include <bits/stdc++.h>
//
//using namespace std;
//
//const int MAXN = 20001;
//const int MAXM = 50001;
//int INF = 1 << 30;
//int a, b, n;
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
//int main() {
//    ios::sync_with_stdio(false);
//    cin.tie(nullptr);
//    cin >> a >> b;
//    n = a * b;
//    int s = ++n;
//    int t = ++n;
//    cntg = 1;
//    for (int i = 1, op, u, v; i <= a; i++) {
//        for (int j = 1; j <= b; j++) {
//            cin >> op;
//            u = (i - 1) * b + j;
//            if (op == 1) {
//                addEdge(s, u, INF);
//                addEdge(u, s, 0);
//            }
//            if (op == 2) {
//                addEdge(u, t, INF);
//                addEdge(t, u, 0);
//            }
//            if (i > 1) {
//                v = u - b;
//                addEdge(u, v, 1);
//                addEdge(v, u, 0);
//                addEdge(v, u, 1);
//                addEdge(u, v, 0);
//            }
//            if (j > 1) {
//                v = u - 1;
//                addEdge(u, v, 1);
//                addEdge(v, u, 0);
//                addEdge(v, u, 1);
//                addEdge(u, v, 0);
//            }
//        }
//    }
//    cout << maxflow(s, t) << '\n';
//    return 0;
//}