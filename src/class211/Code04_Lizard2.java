package class211;

// 蜥蜴，C++版
// 给定r行c列的地图，每个格子上的数字表示石柱高度，0表示没有石柱
// 有些石柱上站着一只蜥蜴，任何时刻一根石柱上最多有一只蜥蜴
// 蜥蜴每次可以跳到平面距离不超过d的另一根石柱上，如果能一步跳到地图外，就算逃走
// 每次起跳时，起点的石柱高度减1，高度降到0石柱就消失了，落点的石柱高度不变
// 求最少有多少只蜥蜴无法逃走
// 1 <= r、c <= 20
// 1 <= d <= 4
// 1 <= 石柱初始高度 <= 3
// 测试链接 : https://www.luogu.com.cn/problem/P2472
// 如下实现是C++的版本，C++版本和java版本逻辑完全一样
// 提交如下代码，可以通过所有测试用例

//#include <bits/stdc++.h>
//
//using namespace std;
//
//const int MAXG = 21;
//const int MAXN = 1001;
//const int MAXM = 20001;
//int INF = 1 << 30;
//int n;
//
//int height[MAXG][MAXG];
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
//    int r, c, d;
//    cin >> r >> c >> d;
//    int k = r * c;
//    n = k << 1;
//    int s = ++n;
//    int t = ++n;
//    cntg = 1;
//    char cha;
//    for (int i = 1; i <= r; i++) {
//        for (int j = 1; j <= c; j++) {
//            int u = (i - 1) * c + j;
//            cin >> cha;
//            height[i][j] = cha - '0';
//            if (height[i][j] > 0) {
//                addEdge(u, k + u, height[i][j]);
//                addEdge(k + u, u, 0);
//                if (i <= d || i + d > r || j <= d || j + d > c) {
//                    addEdge(k + u, t, INF);
//                    addEdge(t, k + u, 0);
//                }
//            }
//        }
//    }
//    int total = 0;
//    for (int i = 1; i <= r; i++) {
//        for (int j = 1; j <= c; j++) {
//            int u = (i - 1) * c + j;
//            cin >> cha;
//            if (cha == 'L') {
//                total++;
//                addEdge(s, u, 1);
//                addEdge(u, s, 0);
//            }
//        }
//    }
//    for (int i = 1; i <= r; i++) {
//        for (int j = 1; j <= c; j++) {
//            int u = (i - 1) * c + j;
//            if (height[i][j] > 0) {
//                for (int x = 1; x <= r; x++) {
//                    for (int y = 1; y <= c; y++) {
//                        int v = (x - 1) * c + y;
//                        int dist = (x - i) * (x - i) + (y - j) * (y - j);
//                        if (u != v && height[x][y] > 0 && dist <= d * d) {
//                            addEdge(k + u, v, INF);
//                            addEdge(v, k + u, 0);
//                        }
//                    }
//                }
//            }
//        }
//    }
//    cout << total - maxflow(s, t) << '\n';
//    return 0;
//}