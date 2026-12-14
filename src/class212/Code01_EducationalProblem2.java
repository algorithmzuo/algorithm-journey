package class212;

// 教育问题，C++版
// 一共有n个点，m条有向边，没有自环和重边，每条边给定起点u、终点v、容量w
// 求从1号点到n号点的最大流，并且把最大流分解成若干条从1到n的路径
// 每条边上通过的流量不能超过容量，所有路径流量之和必须等于最大流
// 如果有多个合法方案，打印任意一个即可
// 第一行打印最大流数值，第二行打印分解出的路径数量p
// 接下来打印p行，每行先打印这条路径的流量、经过点的数量，再依次打印点的编号
// 2 <= n <= 200
// 0 <= m <= n * (n - 1)
// 1 <= w <= 10^9
// 测试链接 : https://codeforces.com/gym/106033/problem/E
// 如下实现是C++的版本，C++版本和java版本逻辑完全一样
// 提交如下代码，可以通过所有测试用例

//#include <bits/stdc++.h>
//
//using namespace std;
//
//using ll = long long;
//
//const int MAXN = 201;
//const int MAXM = 50001;
//ll INF = 1LL << 60;
//int n;
//
//int head[MAXN];
//int nxt[MAXM << 1];
//int to[MAXM << 1];
//ll limit[MAXM << 1];
//int cntg;
//
//int dis[MAXN];
//int que[MAXN];
//int cur[MAXN];
//
//int path[MAXN];
//int pathLen;
//ll pathFlow;
//
//int pathSiz;
//string pathStr;
//
//void addEdge(int u, int v, ll w) {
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
//            ll lim = limit[e];
//            if (dis[v] == n && lim > 0) {
//                dis[v] = dis[u] + 1;
//                que[++r] = v;
//            }
//        }
//    }
//}
//
//ll dfs(int u, ll rest, int t) {
//    if (u == t) {
//        return rest;
//    }
//    ll flow = 0;
//    for (int e = cur[u]; e > 0 && rest > 0; e = nxt[e]) {
//        cur[u] = e;
//        int v = to[e];
//        ll lim = limit[e];
//        if (dis[u] + 1 == dis[v] && lim > 0) {
//            ll k = dfs(v, min(rest, lim), t);
//            flow += k;
//            rest -= k;
//            limit[e] -= k;
//            limit[e ^ 1] += k;
//        }
//    }
//    return flow;
//}
//
//ll maxflow(int s, int t) {
//    ll ans = 0;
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
//void findPath(int u, ll rest, int t) {
//    if (u == t) {
//        path[++pathLen] = u;
//        pathFlow = rest;
//        return;
//    }
//    for (int e = cur[u]; e > 0; e = nxt[e], cur[u] = e) {
//        int v = to[e];
//        ll lim = limit[e];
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
//void generatePaths(int s, int t) {
//    pathLen = 0;
//    pathFlow = 0;
//    findPath(s, INF, t);
//    while (pathLen > 0) {
//        pathSiz++;
//        pathStr += to_string(pathFlow) + ' ' + to_string(pathLen);
//        for (int j = pathLen; j >= 1; j--) {
//            pathStr += ' ' + to_string(path[j]);
//        }
//        pathStr += '\n';
//        pathLen = 0;
//        pathFlow = 0;
//        findPath(s, INF, t);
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
//    for (int i = 1, u, v, w; i <= m; i++) {
//        cin >> u >> v >> w;
//        addEdge(u, v, w);
//        addEdge(v, u, 0);
//    }
//    cout << maxflow(s, t) << '\n';
//    rebuildGraph();
//    bfs(s);
//    while (dis[t] != n) {
//        generatePaths(s, t);
//        bfs(s);
//    }
//    cout << pathSiz << '\n';
//    cout << pathStr;
//    return 0;
//}