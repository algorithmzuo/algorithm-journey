package class212;

// 混合图的欧拉回路，C++版
// 一共有p个点、m条边，题目保证，如果忽略边的方向，图是连通的
// 每条边的格式 a b op，含义如下
// 如果op为D，表示方向从a到b，如果op为U，表示允许方向任选一个
// 求解能否给所有无向边定向，使得图中存在欧拉回路
// 欧拉回路是从某个点出发，每条边恰好经过一次，最后回到出发点
// 如果无解，打印 "No euler circuit exist"
// 如果有解，打印任意一条欧拉回路，一共m+1个点，首尾都是起点
// 题目可能包含多组测试数据，每个答案之间打印空行
// 1 <= 测试组数 <= 20    1 <= p <= 100    1 <= m <= 500
// 测试链接 : https://www.luogu.com.cn/problem/UVA10735
// 测试链接 : https://onlinejudge.org/index.php?option=com_onlinejudge&Itemid=8&category=19&page=show_problem&problem=1676
// 如下实现是C++的版本，C++版本和java版本逻辑完全一样
// 提交如下代码，可以通过所有测试用例

//#include <bits/stdc++.h>
//
//using namespace std;
//
//const int MAXN = 201;
//const int MAXM = 1001;
//int INF = 1 << 30;
//int p, m, n;
//
//int a[MAXM];
//int b[MAXM];
//char op[MAXM];
//
//int outDeg[MAXN];
//int inDeg[MAXN];
//
//int eid[MAXM];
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
//void buildGraph() {
//    for (int i = 1; i <= n; i++) {
//        head[i] = outDeg[i] = inDeg[i] = 0;
//    }
//    for (int i = 1, u, v; i <= m; i++) {
//        u = a[i];
//        v = b[i];
//        outDeg[u]++;
//        inDeg[v]++;
//        if (op[i] == 'D') {
//            eid[i] = 0;
//        } else {
//            addEdge(u, v, 1);
//            eid[i] = cntg;
//            addEdge(v, u, 0);
//        }
//    }
//}
//
//bool check(int s, int t) {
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
//        e = eid[i];
//        if (e > 0 && limit[e ^ 1] > 0) {
//            addEdge(v, u, 0);
//        } else {
//            addEdge(u, v, 0);
//        }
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
//    }
//    path[++cntp] = u;
//}
//
//bool compute() {
//    n = p;
//    int s = ++n;
//    int t = ++n;
//    cntg = 1;
//    buildGraph();
//    if (!check(s, t)) {
//        return false;
//    }
//    rebuildGraph();
//    cntp = 0;
//    euler(1);
//    return cntp == m + 1;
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
//            cin >> a[i] >> b[i] >> op[i];
//        }
//        if (compute()) {
//            for (int i = cntp; i >= 1; i--) {
//                cout << path[i] << ' ';
//            }
//            cout << '\n';
//        } else {
//            cout << "No euler circuit exist\n";
//        }
//        cout << '\n';
//    }
//    return 0;
//}