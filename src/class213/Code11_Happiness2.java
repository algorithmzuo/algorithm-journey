package class213;

// 幸福感，C++版
// 班上的座位排成a行b列，每个同学都要选择文科或者理科
// 给定每个同学选文科的喜悦值、选理科的喜悦值
// 任意两个上下相邻或者左右相邻的同学，都是一对好朋友
// 给定每对好朋友都选文科的额外喜悦值、都选理科的额外喜悦值
// 如果两个好朋友选择不同，那么没有额外喜悦值
// 确定每个同学的选择，打印能获得的最大喜悦值总和
// 1 <= a, b <= 100
// 0 <= 喜悦值 <= 5000
// 测试链接 : https://www.luogu.com.cn/problem/P1646
// 如下实现是C++的版本，C++版本和java版本逻辑完全一样
// 提交如下代码，可以通过所有测试用例

//#include <bits/stdc++.h>
//
//using namespace std;
//
//const int MAXN = 50001;
//const int MAXM = 200001;
//int INF = 1 << 30;
//int a, b, n;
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
//void bothArt(int u, int v, int w, int s) {
//    int x = ++n;
//    addEdge(s, x, w);
//    addEdge(x, s, 0);
//    addEdge(x, u, INF);
//    addEdge(u, x, 0);
//    addEdge(x, v, INF);
//    addEdge(v, x, 0);
//}
//
//void bothScience(int u, int v, int w, int t) {
//    int y = ++n;
//    addEdge(y, t, w);
//    addEdge(t, y, 0);
//    addEdge(u, y, INF);
//    addEdge(y, u, 0);
//    addEdge(v, y, INF);
//    addEdge(y, v, 0);
//}
//
//int main() {
//    ios::sync_with_stdio(false);
//    cin.tie(nullptr);
//    cin >> a >> b;
//    n = a * b;
//    int s = ++n;
//    int t = ++n;
//    cntg = 1;
//    int sum = 0;
//    for (int i = 1, u, w; i <= a; i++) {
//        for (int j = 1; j <= b; j++) {
//            u = (i - 1) * b + j;
//            cin >> w;
//            sum += w;
//            addEdge(s, u, w);
//            addEdge(u, s, 0);
//        }
//    }
//    for (int i = 1, u, w; i <= a; i++) {
//        for (int j = 1; j <= b; j++) {
//            u = (i - 1) * b + j;
//            cin >> w;
//            sum += w;
//            addEdge(u, t, w);
//            addEdge(t, u, 0);
//        }
//    }
//    for (int i = 1, u, v, w; i < a; i++) {
//        for (int j = 1; j <= b; j++) {
//            u = (i - 1) * b + j;
//            v = u + b;
//            cin >> w;
//            sum += w;
//            bothArt(u, v, w, s);
//        }
//    }
//    for (int i = 1, u, v, w; i < a; i++) {
//        for (int j = 1; j <= b; j++) {
//            u = (i - 1) * b + j;
//            v = u + b;
//            cin >> w;
//            sum += w;
//            bothScience(u, v, w, t);
//        }
//    }
//    for (int i = 1, u, v, w; i <= a; i++) {
//        for (int j = 1; j < b; j++) {
//            u = (i - 1) * b + j;
//            v = u + 1;
//            cin >> w;
//            sum += w;
//            bothArt(u, v, w, s);
//        }
//    }
//    for (int i = 1, u, v, w; i <= a; i++) {
//        for (int j = 1; j < b; j++) {
//            u = (i - 1) * b + j;
//            v = u + 1;
//            cin >> w;
//            sum += w;
//            bothScience(u, v, w, t);
//        }
//    }
//    cout << sum - maxflow(s, t) << '\n';
//    return 0;
//}