package class212;

// 星际战争，C++版
// 一共有k个机甲，m件武器，机甲j的初始装甲值为a[j]，武器i的攻击力为b[i]
// 攻击是连续进行的，武器伤害值 = 攻击力 * 攻击秒数
// 机甲受到的累计伤害 >= 初始装甲值，机甲就会被摧毁
// 给定矩阵mat，mat[i][j]表示武器i是否能攻击机甲j
// 一件武器同一时刻只能攻击一个机甲，可以随时切换目标，不同武器可以同时攻击一个机甲
// 求摧毁所有机甲至少需要多少秒，答案允许的绝对误差为0.001秒，题目保证有解
// 1 <= k、m <= 50
// 1 <= a[j] <= 100000
// 1 <= b[i] <= 1000
// 测试链接 : https://www.luogu.com.cn/problem/P3324
// 如下实现是C++的版本，C++版本和java版本逻辑完全一样
// 提交如下代码，可以通过所有测试用例

//#include <bits/stdc++.h>
//
//using namespace std;
//
//const int MAXK = 51;
//const int MAXN = 201;
//const int MAXM = 3001;
//double INF = 1e18;
//
//int k, m, n, s, t;
//int a[MAXK];
//int b[MAXK];
//int mat[MAXK][MAXK];
//
//int head[MAXN];
//int nxt[MAXM << 1];
//int to[MAXM << 1];
//double limit[MAXM << 1];
//int cntg;
//
//int dis[MAXN];
//int que[MAXN];
//int cur[MAXN];
//
//void addEdge(int u, int v, double w) {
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
//            double lim = limit[e];
//            if (dis[v] == n && lim > 0) {
//                dis[v] = dis[u] + 1;
//                que[++r] = v;
//            }
//        }
//    }
//}
//
//double dfs(int u, double rest, int t) {
//    if (u == t) {
//        return rest;
//    }
//    double flow = 0;
//    for (int e = cur[u]; e > 0 && rest > 0; e = nxt[e]) {
//        cur[u] = e;
//        int v = to[e];
//        double lim = limit[e];
//        if (dis[u] + 1 == dis[v] && lim > 0) {
//            double k = dfs(v, min(rest, lim), t);
//            flow += k;
//            rest -= k;
//            limit[e] -= k;
//            limit[e ^ 1] += k;
//        }
//    }
//    return flow;
//}
//
//double maxflow(int s, int t) {
//    double flow = 0;
//    bfs(s);
//    while (dis[t] != n) {
//        flow += dfs(s, INF, t);
//        bfs(s);
//    }
//    return flow;
//}
//
//bool check(double sec, double sum) {
//    fill(head + 1, head + n + 1, 0);
//    cntg = 1;
//    for (int i = 1; i <= m; i++) {
//        addEdge(s, i + k, sec * b[i]);
//        addEdge(i + k, s, 0);
//        for (int j = 1; j <= k; j++) {
//            if (mat[i][j] == 1) {
//                addEdge(i + k, j, a[j]);
//                addEdge(j, i + k, 0);
//            }
//        }
//    }
//    for (int j = 1; j <= k; j++) {
//        addEdge(j, t, a[j]);
//        addEdge(t, j, 0);
//    }
//    return maxflow(s, t) >= sum;
//}
//
//double compute() {
//    double sum = 0;
//    for (int i = 1; i <= k; i++) {
//        sum += a[i];
//    }
//    double l = 0, r = sum;
//    for (int i = 1; i <= 60; i++) {
//        double mid = (l + r) / 2;
//        if (check(mid, sum)) {
//            r = mid;
//        } else {
//            l = mid;
//        }
//    }
//    return l;
//}
//
//int main() {
//    scanf("%d%d", &k, &m);
//    n = k + m;
//    s = ++n;
//    t = ++n;
//    for (int j = 1; j <= k; j++) {
//        scanf("%d", &a[j]);
//    }
//    for (int i = 1; i <= m; i++) {
//        scanf("%d", &b[i]);
//    }
//    for (int i = 1; i <= m; i++) {
//        for (int j = 1; j <= k; j++) {
//            scanf("%d", &mat[i][j]);
//        }
//    }
//    printf("%.4f\n", compute());
//    return 0;
//}