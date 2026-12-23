package class213;

// 路径，C++版
// 一共n个点，m条有向边，可能有重边，给定每条边的起点、终点和长度w
// 封锁一条边的代价为这条边的长度，封锁后不能再经过这条边
// 希望封锁若干条边，使1号点到n号点的最短路变长，或者无法到达
// 打印最小的封锁总代价，如果一开始1号点就无法到达n号点，打印0
// 第一行给定测试数据组数t，每组数据先给定n和m，然后给定m条边
// 1 <= t <= 10
// 1 <= n, m <= 10^4
// 1 <= w <= 10^9
// 测试链接 : https://acm.hdu.edu.cn/showproblem.php?pid=6582
// 如下实现是C++的版本，C++版本和java版本逻辑完全一样
// 提交如下代码，可以通过所有测试用例

//#include <bits/stdc++.h>
//
//using namespace std;
//
//using ll = long long;
//
//const int MAXN = 10001;
//const int MAXM = 10001;
//ll INF = 1LL << 60;
//int n, m;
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
//struct HeapNode {
//    ll dist;
//    int u;
//
//    bool operator<(const HeapNode &other) const {
//        return dist > other.dist;
//    }
//};
//
//priority_queue<HeapNode> heap;
//ll dist[MAXN];
//bool vis[MAXN];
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
//void dijkstra(int s) {
//    for (int i = 1; i <= n; i++) {
//        dist[i] = INF;
//        vis[i] = false;
//    }
//    dist[s] = 0;
//    heap = priority_queue<HeapNode>();
//    heap.push({0, s});
//    while (!heap.empty()) {
//        HeapNode c = heap.top();
//        heap.pop();
//        ll d = c.dist;
//        int u = c.u;
//        if (!vis[u]) {
//            vis[u] = true;
//            for (int e = head[u]; e > 0; e = nxt[e]) {
//                int v = to[e];
//                ll w = limit[e];
//                if ((e & 1) == 0 && !vis[v] && dist[v] > d + w) {
//                    dist[v] = d + w;
//                    heap.push({dist[v], v});
//                }
//            }
//        }
//    }
//}
//
//ll compute() {
//    if (1 == n) {
//        return 0;
//    }
//    dijkstra(1);
//    if (dist[n] == INF) {
//        return 0;
//    }
//    for (int e = 2; e <= cntg; e += 2) {
//        int u = to[e ^ 1];
//        int v = to[e];
//        ll w = limit[e];
//        if (dist[u] + w != dist[v]) {
//            limit[e] = 0;
//        }
//    }
//    return maxflow(1, n);
//}
//
//int main() {
//    ios::sync_with_stdio(false);
//    cin.tie(nullptr);
//    int test;
//    cin >> test;
//    for (int c = 1; c <= test; c++) {
//        cin >> n >> m;
//        cntg = 1;
//        for (int i = 1; i <= n; i++) {
//            head[i] = 0;
//        }
//        for (int i = 1, u, v, w; i <= m; i++) {
//            cin >> u >> v >> w;
//            addEdge(u, v, w);
//            addEdge(v, u, 0);
//        }
//        cout << compute() << '\n';
//    }
//    return 0;
//}