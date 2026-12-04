package class211;

// 士兵旅行，C++版
// 一共k个城市，m条双向道路，没有自环和重边，给定城市i初始士兵数a[i]
// 每名士兵可以留在原城市，也可以沿一条道路走到相邻城市，最多移动一次
// 希望移动结束后，每个城市i都恰好有b[i]个士兵，如果无解打印"NO"
// 如果有解打印"YES"，然后打印k * k的矩阵ans，代表任意一个合法方案
// ans[i][j]表示原来在城市i、最后在城市j的士兵数
// 1 <= k <= 100
// 0 <= m <= 200
// 0 <= a[i]、b[i] <= 100
// 测试链接 : https://www.luogu.com.cn/problem/CF546E
// 测试链接 : https://codeforces.com/problemset/problem/546/E
// 如下实现是C++的版本，C++版本和java版本逻辑完全一样
// 提交如下代码，可以通过所有测试用例

//#include <bits/stdc++.h>
//
//using namespace std;
//
//const int MAXN = 501;
//const int MAXM = 1001;
//int INF = 1 << 30;
//int n;
//
//int arr[MAXN];
//int ans[MAXN][MAXN];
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
//void getAns(int k) {
//    for (int source = 1; source <= k; source++) {
//        for (int e = head[source]; e > 0; e = nxt[e]) {
//            int v = to[e];
//            int target = v - k;
//            if (target >= 1 && target <= k) {
//                ans[source][target] = limit[e ^ 1];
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
//    n = k << 1;
//    int s = ++n;
//    int t = ++n;
//    cntg = 1;
//    int suma = 0;
//    for (int i = 1; i <= k; i++) {
//        cin >> arr[i];
//        suma += arr[i];
//        addEdge(s, i, arr[i]);
//        addEdge(i, s, 0);
//        addEdge(i, i + k, arr[i]);
//        addEdge(i + k, i, 0);
//    }
//    int sumb = 0;
//    for (int i = 1, b; i <= k; i++) {
//        cin >> b;
//        sumb += b;
//        addEdge(i + k, t, b);
//        addEdge(t, i + k, 0);
//    }
//    for (int i = 1, u, v; i <= m; i++) {
//        cin >> u >> v;
//        addEdge(u, v + k, arr[u]);
//        addEdge(v + k, u, 0);
//        addEdge(v, u + k, arr[v]);
//        addEdge(u + k, v, 0);
//    }
//    if (suma != sumb || maxflow(s, t) != suma) {
//        cout << "NO" << '\n';
//    } else {
//        getAns(k);
//        cout << "YES" << '\n';
//        for (int i = 1; i <= k; i++) {
//            for (int j = 1; j <= k; j++) {
//                cout << ans[i][j] << ' ';
//            }
//            cout << '\n';
//        }
//    }
//    return 0;
//}