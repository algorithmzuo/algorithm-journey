package class213;

// 小M的作物，C++版
// 一共p种作物，每种作物都要选择耕种的土地，耕地A或者耕地B，二选一
// 给定每种作物在耕地A的收益，再给定每种作物在耕地B的收益
// 一共m个组合，格式为 k c d <k个作物的编号>，含义如下
// 组合涉及k种作物，给出k个编号，都种在A的额外收益为c，都种在B的额外收益为d
// 如果这k种作物没有都种在一起，那么该组合没有额外收益
// 你来确定每种作物耕种在哪，打印能获得的最大收益总和
// 1 <= k < p <= 1000
// 1 <= m <= 1000
// 0 <= 收益值 <= 1000
// 测试链接 : https://www.luogu.com.cn/problem/P1361
// 如下实现是C++的版本，C++版本和java版本逻辑完全一样
// 提交如下代码，可以通过所有测试用例

//#include <bits/stdc++.h>
//
//using namespace std;
//
//const int MAXN = 5001;
//const int MAXM = 3000001;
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
//    cin >> p;
//    n = p;
//    int s = ++n;
//    int t = ++n;
//    cntg = 1;
//    int sum = 0;
//    for (int i = 1, w; i <= p; i++) {
//        cin >> w;
//        sum += w;
//        addEdge(s, i, w);
//        addEdge(i, s, 0);
//    }
//    for (int i = 1, w; i <= p; i++) {
//        cin >> w;
//        sum += w;
//        addEdge(i, t, w);
//        addEdge(t, i, 0);
//    }
//    cin >> m;
//    for (int i = 1, k, c, d, x, y; i <= m; i++) {
//        cin >> k >> c >> d;
//        sum += c + d;
//        x = ++n;
//        y = ++n;
//        addEdge(s, x, c);
//        addEdge(x, s, 0);
//        addEdge(y, t, d);
//        addEdge(t, y, 0);
//        for (int j = 1, u; j <= k; j++) {
//            cin >> u;
//            addEdge(x, u, INF);
//            addEdge(u, x, 0);
//            addEdge(u, y, INF);
//            addEdge(y, u, 0);
//        }
//    }
//    cout << sum - maxflow(s, t) << '\n';
//    return 0;
//}