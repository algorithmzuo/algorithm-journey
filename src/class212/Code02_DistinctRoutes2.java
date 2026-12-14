package class212;

// 不同的路线，C++版
// 一共有n个点，m条有向边，给定每条边的起点和终点，没有重边
// 每条路线都从1号点出发，到达n号点结束，可选的路线可能有很多
// 所有路线中，每条有向边最多使用一次，不同路线可以经过相同的点
// 先打印最多能选出几条路线，然后对每条路线打印如下两行信息
// 第一行打印经过点的数量，第二行按顺序打印点的编号
// 如果有多个合法方案，打印任意一个即可
// 2 <= n <= 500
// 1 <= m <= 1000
// 测试链接 : https://cses.fi/problemset/task/1711
// 如下实现是C++的版本，C++版本和java版本逻辑完全一样
// 以下代码从注释恢复成正式实现，保存为"main.cpp"文件，提交文件执行

//#include <bits/stdc++.h>
//
//using namespace std;
//
//const int MAXN = 501;
//const int MAXM = 1001;
//int INF = 1 << 30;
//int n;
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
//int path[MAXN];
//int pathLen;
//int pathFlow;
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
//    int ans = 0;
//    bfs(s);
//    while (dis[t] != n) {
//        ans += dfs(s, INF, t);
//        bfs(s);
//    }
//    return ans;
//}
//
//void rebuildGraph() {
//    for (int i = 1; i <= n; i++) {
//        head[i] = 0;
//    }
//    int esiz = cntg;
//    cntg = 1;
//    for (int e = 2; e <= esiz; e += 2) {
//        if (limit[e ^ 1] > 0) {
//            addEdge(to[e ^ 1], to[e], limit[e ^ 1]);
//        }
//    }
//}
//
//void findPath(int u, int rest, int t) {
//    if (u == t) {
//        path[++pathLen] = u;
//        pathFlow = rest;
//        return;
//    }
//    for (int e = cur[u]; e > 0; e = nxt[e], cur[u] = e) {
//        int v = to[e];
//        int lim = limit[e];
//        if (dis[u] + 1 == dis[v] && lim > 0) {
//            findPath(v, min(rest, lim), t);
//            if (pathLen > 0) {
//                path[++pathLen] = u;
//                limit[e] -= pathFlow;
//                return;
//            }
//        }
//    }
//}
//
//int main() {
//    ios::sync_with_stdio(false);
//    cin.tie(nullptr);
//    int m;
//    cin >> n >> m;
//    int s = 1;
//    int t = n;
//    cntg = 1;
//    for (int i = 1, u, v; i <= m; i++) {
//        cin >> u >> v;
//        addEdge(u, v, 1);
//        addEdge(v, u, 0);
//    }
//    cout << maxflow(s, t) << '\n';
//    rebuildGraph();
//    bfs(s);
//    while (dis[t] != n) {
//        pathLen = 0;
//        pathFlow = 0;
//        findPath(s, INF, t);
//        while (pathLen > 0) {
//            cout << pathLen << '\n';
//            for (int j = pathLen; j >= 1; j--) {
//                cout << path[j] << ' ';
//            }
//            cout << '\n';
//            pathLen = 0;
//            pathFlow = 0;
//            findPath(s, INF, t);
//        }
//        bfs(s);
//    }
//    return 0;
//}