package class211;

// 晚餐，C++版
// 一共k头奶牛，f种食物，d种饮料，每种食物和每种饮料都只有一份
// 每头奶牛给出喜欢食物的种数和饮料的种数，再给出喜欢食物的编号和饮料的编号
// 一头奶牛同时得到一份喜欢的食物和一份喜欢的饮料，才算得到满足
// 求最多能让多少头奶牛得到满足
// 1 <= k、f、d <= 100
// 测试链接 : https://www.luogu.com.cn/problem/P2891
// 如下实现是C++的版本，C++版本和java版本逻辑完全一样
// 提交如下代码，可以通过所有测试用例

//#include <bits/stdc++.h>
//
//using namespace std;
//
//const int MAXN = 501;
//const int MAXM = 30001;
//int INF = 1 << 30;
//int n;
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
//    int k, f, d;
//    cin >> k >> f >> d;
//    int food = k << 1;
//    int drink = food + f;
//    n = k + k + f + d;
//    int s = ++n;
//    int t = ++n;
//    cntg = 1;
//    for (int i = 1; i <= f; i++) {
//        addEdge(s, food + i, 1);
//        addEdge(food + i, s, 0);
//    }
//    for (int i = 1; i <= d; i++) {
//        addEdge(drink + i, t, 1);
//        addEdge(t, drink + i, 0);
//    }
//    for (int i = 1, fsiz, dsiz, u, v; i <= k; i++) {
//        cin >> fsiz >> dsiz;
//        addEdge(i, k + i, 1);
//        addEdge(k + i, i, 0);
//        for (int j = 1; j <= fsiz; j++) {
//            cin >> u;
//            addEdge(food + u, i, 1);
//            addEdge(i, food + u, 0);
//        }
//        for (int j = 1; j <= dsiz; j++) {
//            cin >> v;
//            addEdge(k + i, drink + v, 1);
//            addEdge(drink + v, k + i, 0);
//        }
//    }
//    cout << maxflow(s, t) << '\n';
//    return 0;
//}