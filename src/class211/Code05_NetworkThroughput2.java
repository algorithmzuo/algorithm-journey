package class211;

// 网络吞吐量，C++版
// 一共有k个路由器，m条双向链路，给定每条链路的两个端点和长度
// 给定每个路由器的吞吐量，表示每秒最多能转发多少个数据包
// 起点是1号路由器，终点是k号路由器，两者的吞吐量均无限制，也没有直接链路
// 链路的带宽无限制，数据包只能沿最短路径转发，可以走不同的最短路径
// 求每秒最多能从1号路由器向k号路由器发送多少个数据包
// 1 <= k <= 500
// 1 <= m <= 100000
// 1 <= 链路长度、路由器吞吐量 <= 10^9
// 测试链接 : https://www.luogu.com.cn/problem/P3171
// 如下实现是C++的版本，C++版本和java版本逻辑完全一样
// 提交如下代码，可以通过所有测试用例

//#include <bits/stdc++.h>
//
//using namespace std;
//
//using ll = long long;
//
//const int MAXK = 501;
//const int MAXN = 1001;
//const int MAXM = 200001;
//ll INF = 1LL << 60;
//int n;
//
//ll graph[MAXK][MAXK];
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
//void dijkstra(int s, int k) {
//    for (int i = 1; i <= k; i++) {
//        dist[i] = INF;
//        vis[i] = false;
//    }
//    dist[s] = 0;
//    heap = priority_queue<HeapNode>();
//    heap.push({0, s});
//    while (!heap.empty()) {
//        HeapNode cur = heap.top();
//        heap.pop();
//        ll d = cur.dist;
//        int u = cur.u;
//        if (!vis[u]) {
//            vis[u] = true;
//            for (int v = 1; v <= k; v++) {
//                if (graph[u][v] != INF && !vis[v] && dist[v] > d + graph[u][v]) {
//                    dist[v] = d + graph[u][v];
//                    heap.push({dist[v], v});
//                }
//            }
//        }
//    }
//}
//
//int main() {
//    ios::sync_with_stdio(false);
//    cin.tie(nullptr);
//    int k, m;
//    cin >> k >> m;
//    for (int i = 1; i <= k; i++) {
//        for (int j = 1; j <= k; j++) {
//            graph[i][j] = INF;
//        }
//    }
//    for (int i = 1, u, v, d; i <= m; i++) {
//        cin >> u >> v >> d;
//        if (d < graph[u][v]) {
//            graph[u][v] = d;
//            graph[v][u] = d;
//        }
//    }
//    dijkstra(1, k);
//    n = k << 1;
//    int s = 1;
//    int t = n;
//    cntg = 1;
//    for (int i = 1, w; i <= k; i++) {
//        cin >> w;
//        if (i == 1 || i == k) {
//            addEdge(i, k + i, INF);
//            addEdge(k + i, i, 0);
//        } else {
//            addEdge(i, k + i, w);
//            addEdge(k + i, i, 0);
//        }
//    }
//    for (int u = 1; u <= k; u++) {
//        if (dist[u] != INF) {
//            for (int v = 1; v <= k; v++) {
//                if (graph[u][v] != INF && dist[u] + graph[u][v] == dist[v]) {
//                    addEdge(k + u, v, INF);
//                    addEdge(v, k + u, 0);
//                }
//            }
//        }
//    }
//    cout << maxflow(s, t) << '\n';
//    return 0;
//}