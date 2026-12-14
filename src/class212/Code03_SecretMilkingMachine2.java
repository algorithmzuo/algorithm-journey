package class212;

// 秘密挤奶机，C++版
// 一共有n个区域，m条双向道路，给定每条道路的两个端点和长度
// 两个区域之间可能有多条道路，每条道路都可以单独使用
// 你需要从1号区域走到n号区域，一共k次，每次返回都瞬移回到1号区域
// 所有的k次路线中，每条道路最多走一次，但同一个区域可以重复经过
// 一个方案的指标 = 走过的所有道路中，最长那条道路的长度
// 求最小的方案指标是多少，题目保证一定有解
// 2 <= n <= 200
// 1 <= m <= 40000
// 1 <= k <= 200
// 道路长度 <= 10^6
// 测试链接 : https://www.luogu.com.cn/problem/P1674
// 如下实现是C++的版本，C++版本和java版本逻辑完全一样
// 提交如下代码，可以通过所有测试用例

//#include <bits/stdc++.h>
//
//using namespace std;
//
//const int MAXN = 301;
//const int MAXM = 100001;
//int INF = 1 << 30;
//int n, m, k;
//
//int a[MAXM];
//int b[MAXM];
//int len[MAXM];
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
//bool check(int x) {
//    fill(head + 1, head + n + 1, 0);
//    cntg = 1;
//    for (int i = 1; i <= m; i++) {
//        if (len[i] <= x) {
//            addEdge(a[i], b[i], 1);
//            addEdge(b[i], a[i], 0);
//            addEdge(b[i], a[i], 1);
//            addEdge(a[i], b[i], 0);
//        }
//    }
//    return maxflow(1, n) >= k;
//}
//
//int compute() {
//    int l = 0, r = 0, ans = -1;
//    for (int i = 1; i <= m; i++) {
//        r = max(r, len[i]);
//    }
//    while (l <= r) {
//        int mid = (l + r) >> 1;
//        if (check(mid)) {
//            ans = mid;
//            r = mid - 1;
//        } else {
//            l = mid + 1;
//        }
//    }
//    return ans;
//}
//
//int main() {
//    ios::sync_with_stdio(false);
//    cin.tie(nullptr);
//    cin >> n >> m >> k;
//    for (int i = 1; i <= m; i++) {
//        cin >> a[i] >> b[i] >> len[i];
//    }
//    cout << compute() << '\n';
//    return 0;
//}