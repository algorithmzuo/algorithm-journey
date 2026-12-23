package class213;

// 善意的投票，C++版
// 一共p个小朋友，编号从1到p，通过投票决定是否睡午觉
// 给定每个小朋友的原本意愿，1表示同意，0表示反对
// 一共m对好朋友，给定每对好朋友的编号，保证没有重复对
// 每有一个小朋友的实际投票和原本意愿不相同，冲突数加1
// 每有一对好朋友的实际投票不相同，冲突数加1
// 每个小朋友都可以选择投1或者投0，打印最小的冲突数
// 2 <= p <= 300
// 1 <= m <= p * (p - 1) / 2
// 测试链接 : https://www.luogu.com.cn/problem/P2057
// 如下实现是C++的版本，C++版本和java版本逻辑完全一样
// 提交如下代码，可以通过所有测试用例

//#include <bits/stdc++.h>
//
//using namespace std;
//
//const int MAXN = 501;
//const int MAXM = 100001;
//int INF = 1 << 30;
//int p, m, n;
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
//    cin >> p >> m;
//    n = p;
//    int s = ++n;
//    int t = ++n;
//    cntg = 1;
//    for (int i = 1, v; i <= p; i++) {
//        cin >> v;
//        if (v == 1) {
//            addEdge(s, i, 1);
//            addEdge(i, s, 0);
//        } else {
//            addEdge(i, t, 1);
//            addEdge(t, i, 0);
//        }
//    }
//    for (int i = 1, u, v; i <= m; i++) {
//        cin >> u >> v;
//        addEdge(u, v, 1);
//        addEdge(v, u, 0);
//        addEdge(v, u, 1);
//        addEdge(u, v, 0);
//    }
//    cout << maxflow(s, t) << '\n';
//    return 0;
//}