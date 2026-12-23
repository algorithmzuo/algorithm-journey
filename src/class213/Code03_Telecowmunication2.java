package class213;

// 奶牛的电信，C++版
// 一共p个点，m条无向边，没有重边，给定每条边的两个端点
// 如果破坏一个点，那么和该点相连的所有边都会失效
// 给定两个点的编号a和b，保证a和b之间没有直接相连的边
// 希望使a和b不再连通，但是只能破坏其他点
// 打印最少需要破坏几个点
// 1 <= p <= 100
// 1 <= m <= 600
// 测试链接 : https://www.luogu.com.cn/problem/P1345
// 如下实现是C++的版本，C++版本和java版本逻辑完全一样
// 提交如下代码，可以通过所有测试用例

//#include <bits/stdc++.h>
//
//using namespace std;
//
//const int MAXN = 201;
//const int MAXM = 2001;
//int INF = 1 << 30;
//int p, m, a, b, n;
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
//    cin >> p >> m >> a >> b;
//    n = p << 1;
//    cntg = 1;
//    for (int i = 1; i <= p; i++) {
//        addEdge(i, i + p, 1);
//        addEdge(i + p, i, 0);
//    }
//    for (int i = 1, u, v; i <= m; i++) {
//        cin >> u >> v;
//        addEdge(u + p, v, INF);
//        addEdge(v, u + p, 0);
//        addEdge(v + p, u, INF);
//        addEdge(u, v + p, 0);
//    }
//    cout << maxflow(a + p, b) << '\n';
//    return 0;
//}