package class213;

// 警察追捕，C++版
// 一共n个点，m条无向边，图中没有重边，给定每条边的两个端点
// 希望删除最少的边，使1号点和n号点不再连通
// 第一行打印最少需要删除的边数k
// 然后每行打印一条被删除的边的两个端点
// 如果有多种最优方案，打印任意一种即可
// 2 <= n <= 500
// 1 <= m <= 1000
// 测试链接 : https://cses.fi/problemset/task/1695
// 以下代码从注释恢复成正式实现，保存为"main.cpp"文件，提交文件执行

//#include <bits/stdc++.h>
//
//using namespace std;
//
//const int MAXN = 501;
//const int MAXM = 2001;
//int INF = 1 << 30;
//int n, m;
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
//    cin >> n >> m;
//    cntg = 1;
//    for (int i = 1, u, v; i <= m; i++) {
//        cin >> u >> v;
//        addEdge(u, v, 1);
//        addEdge(v, u, 0);
//        addEdge(v, u, 1);
//        addEdge(u, v, 0);
//    }
//    cout << maxflow(1, n) << '\n';
//    for (int u = 1; u <= n; u++) {
//        if (dis[u] != n) {
//            for (int e = head[u]; e > 0; e = nxt[e]) {
//                int v = to[e];
//                if ((e & 1) == 0 && dis[v] == n) {
//                    cout << u << ' ' << v << '\n';
//                }
//            }
//        }
//    }
//    return 0;
//}