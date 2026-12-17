package class212;

// 桥梁，C++版
// 一共有p个岛屿，m座双向桥，岛屿编号1~p，桥编号1~m，题目保证图连通
// 任意两个岛屿之间最多有一座桥，桥的格式 u v x y，含义如下
// 桥的两个端点u、v，从u到v的风速为x，从v到u的风速为y
// 从1号岛出发，每座桥恰好经过一次，最后回到1号岛
// 一条路线的疲劳程度 = 沿途遇到的最大风速
// 求最小的疲劳程度，并且打印最小疲劳程度的路线，任意一条即可
// 如果无解，打印 "NIE"
// 如果有解，第一行打印最小的疲劳程度，第二行依次打印经过的m座桥的编号
// 2 <= p <= 1000    1 <= m <= 2000    1 <= x、y <= 1000
// 测试链接 : https://www.luogu.com.cn/problem/P3511
// 如下实现是C++的版本，C++版本和java版本逻辑完全一样
// 提交如下代码，可以通过所有测试用例

//#include <bits/stdc++.h>
//
//using namespace std;
//
//const int MAXN = 2001;
//const int MAXM = 5001;
//int INF = 1 << 30;
//int p, m, n;
//
//int a[MAXM];
//int b[MAXM];
//int low[MAXM];
//int high[MAXM];
//
//int outDeg[MAXN];
//int inDeg[MAXN];
//
//int edgeId[MAXM];
//int bridgeId[MAXM << 1];
//
//int path[MAXM];
//int cntp;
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
//    int ans = 0;
//    bfs(s);
//    while (dis[t] != n) {
//        ans += dfs(s, INF, t);
//        bfs(s);
//    }
//    return ans;
//}
//
//void buildGraph(int x) {
//    for (int i = 1; i <= n; i++) {
//        head[i] = outDeg[i] = inDeg[i] = 0;
//    }
//    for (int i = 1, u, v; i <= m; i++) {
//        u = a[i];
//        v = b[i];
//        outDeg[u]++;
//        inDeg[v]++;
//        if (high[i] <= x) {
//            addEdge(u, v, 1);
//            edgeId[i] = cntg;
//            addEdge(v, u, 0);
//        } else {
//            edgeId[i] = 0;
//        }
//    }
//}
//
//bool check(int x, int s, int t) {
//    cntg = 1;
//    buildGraph(x);
//    int diff, w;
//    int sum = 0;
//    for (int i = 1; i <= p; i++) {
//        diff = outDeg[i] - inDeg[i];
//        if (diff == 0) {
//            continue;
//        }
//        if ((diff & 1) != 0) {
//            return false;
//        }
//        w = diff / 2;
//        if (diff > 0) {
//            addEdge(s, i, w);
//            addEdge(i, s, 0);
//            sum += w;
//        } else {
//            addEdge(i, t, -w);
//            addEdge(t, i, 0);
//        }
//    }
//    return maxflow(s, t) == sum;
//}
//
//void rebuildGraph() {
//    for (int i = 1; i <= n; i++) {
//        head[i] = 0;
//    }
//    for (int i = 1, u, v, e; i <= m; i++) {
//        u = a[i];
//        v = b[i];
//        e = edgeId[i];
//        if (e > 0 && limit[e ^ 1] > 0) {
//            addEdge(v, u, 0);
//        } else {
//            addEdge(u, v, 0);
//        }
//        bridgeId[cntg] = i;
//    }
//    for (int i = 1; i <= n; i++) {
//        cur[i] = head[i];
//    }
//}
//
//void euler(int u) {
//    for (int e = cur[u]; e > 0; e = cur[u]) {
//        cur[u] = nxt[e];
//        euler(to[e]);
//        path[++cntp] = bridgeId[e];
//    }
//}
//
//int compute() {
//    n = p;
//    int s = ++n;
//    int t = ++n;
//    int l = 0, r = 0;
//    for (int i = 1; i <= m; i++) {
//        l = max(l, low[i]);
//        r = max(r, high[i]);
//    }
//    int ans = -1;
//    while (l <= r) {
//        int mid = (l + r) >> 1;
//        if (check(mid, s, t)) {
//            ans = mid;
//            r = mid - 1;
//        } else {
//            l = mid + 1;
//        }
//    }
//    if (ans == -1) {
//        return -1;
//    }
//    check(ans, s, t);
//    rebuildGraph();
//    cntp = 0;
//    euler(1);
//    return ans;
//}
//
//int main() {
//    ios::sync_with_stdio(false);
//    cin.tie(nullptr);
//    cin >> p >> m;
//    for (int i = 1, u, v, x, y; i <= m; i++) {
//        cin >> u >> v >> x >> y;
//        if (x <= y) {
//            a[i] = u;
//            b[i] = v;
//            low[i] = x;
//            high[i] = y;
//        } else {
//            a[i] = v;
//            b[i] = u;
//            low[i] = y;
//            high[i] = x;
//        }
//    }
//    int ans = compute();
//    if (ans == -1) {
//        cout << "NIE" << '\n';
//    } else {
//        cout << ans << '\n';
//        for (int i = cntp; i >= 1; i--) {
//            cout << path[i] << ' ';
//        }
//        cout << '\n';
//    }
//    return 0;
//}