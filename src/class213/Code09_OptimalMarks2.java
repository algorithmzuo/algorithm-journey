package class213;

// 最优标记，C++版
// 一共p个点，m条无向边，给定每条边的两个端点
// 每个点的点权都是非负整数，不同点的点权可以相同
// 给定k个不同的点编号，以及对应的点权，你可以设置剩下点的点权
// 每条边的边权为两端点权的异或值，先保证所有边的边权之和最小
// 在此基础上，再保证所有点的点权之和最小
// 按照编号从小到大，依次打印点权，每行一个，找到任意一种最优方案即可
// 测试组数10以内      0 <= 点权 <= 2^31 - 1
// 1 <= p <= 500     0 <= m <= 3000
// 测试链接 : https://www.luogu.com.cn/problem/SP839
// 测试链接 : https://www.spoj.com/problems/OPTM/
// 如下实现是C++的版本，C++版本和java版本逻辑完全一样
// 提交如下代码，可以通过所有测试用例

//#include <bits/stdc++.h>
//
//using namespace std;
//
//const int MAXN = 1001;
//const int MAXM = 10001;
//int INF = 1 << 30;
//int p, m, n;
//
//int a[MAXM];
//int b[MAXM];
//
//int init[MAXN];
//int ans[MAXN];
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
//void compute() {
//    n = p;
//    int s = ++n;
//    int t = ++n;
//    for (int bit = 0; bit <= 30; bit++) {
//        cntg = 1;
//        for (int i = 1; i <= n; i++) {
//            head[i] = 0;
//        }
//        int curb = 1 << bit;
//        for (int i = 1; i <= p; i++) {
//            if (init[i] != -1) {
//                if ((init[i] & curb) != 0) {
//                    addEdge(s, i, INF);
//                    addEdge(i, s, 0);
//                } else {
//                    addEdge(i, t, INF);
//                    addEdge(t, i, 0);
//                }
//            }
//        }
//        for (int i = 1; i <= m; i++) {
//            addEdge(a[i], b[i], 1);
//            addEdge(b[i], a[i], 0);
//            addEdge(b[i], a[i], 1);
//            addEdge(a[i], b[i], 0);
//        }
//        maxflow(s, t);
//        for (int i = 1; i <= p; i++) {
//            if (dis[i] != n) {
//                ans[i] |= curb;
//            }
//        }
//    }
//}
//
//int main() {
//    ios::sync_with_stdio(false);
//    cin.tie(nullptr);
//    int test;
//    cin >> test;
//    for (int c = 1; c <= test; c++) {
//        cin >> p >> m;
//        for (int i = 1; i <= m; i++) {
//            cin >> a[i] >> b[i];
//        }
//        for (int i = 1; i <= p; i++) {
//            init[i] = -1;
//            ans[i] = 0;
//        }
//        int k;
//        cin >> k;
//        for (int i = 1, u; i <= k; i++) {
//            cin >> u;
//            cin >> init[u];
//        }
//        compute();
//        for (int i = 1; i <= p; i++) {
//            cout << ans[i] << '\n';
//        }
//    }
//    return 0;
//}