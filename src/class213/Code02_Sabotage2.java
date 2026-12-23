package class213;

// 破坏，C++版
// 一共n个点，m条无向边，图中没有重边，给定每条边的两个端点和权值
// 破坏一条边的代价为该边的边权，希望破坏若干边，能使1号点和2号点不连通
// 要求破坏的总代价最小，打印每条被破坏的边的两个端点，输出任意一种最优方案
// 包含多组测试数据，每组测试结果打印后，额外打印一个空行
// 2 <= n <= 50
// 1 <= m <= 500
// 1 <= w <= 40000000
// 测试链接 : https://www.luogu.com.cn/problem/UVA10480
// 测试链接 : https://onlinejudge.org/index.php?option=com_onlinejudge&Itemid=8&category=16&page=show_problem&problem=1421
// 如下实现是C++的版本，C++版本和java版本逻辑完全一样
// 提交如下代码，可以通过所有测试用例

//#include <bits/stdc++.h>
//
//using namespace std;
//
//using ll = long long;
//
//const int MAXN = 51;
//const int MAXM = 1001;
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
//    cin >> n >> m;
//    while (n != 0 || m != 0) {
//        cntg = 1;
//        for (int i = 1; i <= n; i++) {
//            head[i] = 0;
//        }
//        for (int i = 1, u, v, w; i <= m; i++) {
//            cin >> u >> v >> w;
//            addEdge(u, v, w);
//            addEdge(v, u, 0);
//            addEdge(v, u, w);
//            addEdge(u, v, 0);
//        }
//        maxflow(1, 2);
//        for (int u = 1; u <= n; u++) {
//            if (dis[u] != n) {
//                for (int e = head[u]; e > 0; e = nxt[e]) {
//                    int v = to[e];
//                    if ((e & 1) == 0 && dis[v] == n) {
//                        cout << u << ' ' << v << '\n';
//                    }
//                }
//            }
//        }
//        cout << '\n';
//        cin >> n >> m;
//    }
//    return 0;
//}