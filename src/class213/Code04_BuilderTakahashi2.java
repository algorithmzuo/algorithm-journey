package class213;

// 建筑师高桥，C++版
// 一共p个点，m条无向边，给定每条边的两个端点
// 保证图是连通的，没有重边和自环，1号点和p号点之间没有直接相连的边
// 给定破坏每个点的代价，点被破坏就不能通过了，1号点和p号点的代价为0
// 破坏1号点和p号点之外的其他点，希望使1号点和p号点不再连通
// 第一行打印最小的总代价，第二行打印破坏的点数，第三行打印这些点的编号
// 如果有多种最优方案，打印任意一种即可
// 3 <= p <= 100
// 1 <= 其他点的破坏代价 <= 10^9
// 测试链接 : https://atcoder.jp/contests/abc239/tasks/abc239_g
// 如下实现是C++的版本，C++版本和java版本逻辑完全一样
// 提交如下代码，可以通过所有测试用例

//#include <bits/stdc++.h>
//
//using namespace std;
//
//using ll = long long;
//
//const int MAXN = 201;
//const int MAXM = 10001;
//ll INF = 1LL << 60;
//int p, m, n;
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
//int ans[MAXN];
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
//    ll flow = 0;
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
//    cin >> p >> m;
//    n = p << 1;
//    cntg = 1;
//    for (int i = 1, u, v; i <= m; i++) {
//        cin >> u >> v;
//        addEdge(u + p, v, INF);
//        addEdge(v, u + p, 0);
//        addEdge(v + p, u, INF);
//        addEdge(u, v + p, 0);
//    }
//    for (int i = 1, w; i <= p; i++) {
//        cin >> w;
//        addEdge(i, i + p, w);
//        addEdge(i + p, i, 0);
//    }
//    cout << maxflow(1 + p, p) << '\n';
//    int k = 0;
//    for (int i = 2; i < p; i++) {
//        if (dis[i] != n && dis[i + p] == n) {
//            ans[++k] = i;
//        }
//    }
//    cout << k << '\n';
//    for (int i = 1; i <= k; i++) {
//        cout << ans[i] << ' ';
//    }
//    cout << '\n';
//    return 0;
//}