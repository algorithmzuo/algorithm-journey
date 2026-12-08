package class211;

// 家园，C++版
// 地球站点编号为0，月球站点编号为-1，地月之间有p个太空站点，编号1~p
// 一共m艘飞船，每艘飞船的数据格式 cap siz <siz个编号>，含义如下
// 载客上限为cap，航线是siz个站点组成的环，给出陆续通过的站点
// 初始是0时刻，每艘飞船都在各自航线第一个站点的位置
// 每过1个单位时间，每艘飞船前进一站，到达末站后会回到首站
// 站点可以容纳任意人数，人能在站点等候，或者在飞船停靠时上下船或者换船
// 初始时k个人都在地球，求所有人送到月球的最短用时，无解则打印0
// 1 <= p <= 13    1 <= m <= 20    1 <= k <= 50
// 测试链接 : https://www.luogu.com.cn/problem/P2754
// 如下实现是C++的版本，C++版本和java版本逻辑完全一样
// 提交如下代码，可以通过所有测试用例

//#include <bits/stdc++.h>
//
//using namespace std;
//
//const int MAXT = 31;
//const int MAXN = 20001;
//const int MAXM = 50001;
//int INF = 1 << 30;
//int n;
//
//int cap[MAXT];
//int siz[MAXT];
//int route[MAXT][MAXT];
//
//int fa[MAXT];
//int preNode[MAXT];
//int curNode[MAXT];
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
//int find(int x) {
//    if (x != fa[x]) {
//        fa[x] = find(fa[x]);
//    }
//    return fa[x];
//}
//
//bool check(int p, int m) {
//    for (int i = 1; i <= p + 2; i++) {
//        fa[i] = i;
//    }
//    for (int i = 1; i <= m; i++) {
//        if (cap[i] > 0) {
//            for (int j = 2; j <= siz[i]; j++) {
//                fa[find(route[i][1])] = find(route[i][j]);
//            }
//        }
//    }
//    return find(p + 1) == find(p + 2);
//}
//
//int compute(int p, int m, int k) {
//    n = p + 2;
//    cntg = 1;
//    int s = ++n;
//    int t = ++n;
//    int earth = p + 1;
//    int moon = p + 2;
//    addEdge(s, earth, k);
//    addEdge(earth, s, 0);
//    addEdge(moon, t, k);
//    addEdge(t, moon, 0);
//    preNode[earth] = curNode[earth] = earth;
//    preNode[moon] = curNode[moon] = moon;
//    for (int i = 1; i <= p; i++) {
//        curNode[i] = i;
//    }
//    int flow = 0;
//    int day = 0;
//    while (flow != k) {
//        day++;
//        for (int i = 1; i <= p; i++) {
//            preNode[i] = curNode[i];
//        }
//        for (int i = 1; i <= p; i++) {
//            curNode[i] = ++n;
//            addEdge(preNode[i], curNode[i], INF);
//            addEdge(curNode[i], preNode[i], 0);
//        }
//        for (int i = 1; i <= m; i++) {
//            int source = route[i][(day - 1) % siz[i] + 1];
//            int target = route[i][day % siz[i] + 1];
//            addEdge(preNode[source], curNode[target], cap[i]);
//            addEdge(curNode[target], preNode[source], 0);
//        }
//        flow += maxflow(s, t);
//    }
//    return day;
//}
//
//int main() {
//    ios::sync_with_stdio(false);
//    cin.tie(nullptr);
//    int p, m, k;
//    cin >> p >> m >> k;
//    for (int i = 1; i <= m; i++) {
//        cin >> cap[i] >> siz[i];
//        for (int j = 1; j <= siz[i]; j++) {
//            cin >> route[i][j];
//            if (route[i][j] == 0) {
//                route[i][j] = p + 1;
//            }
//            if (route[i][j] == -1) {
//                route[i][j] = p + 2;
//            }
//        }
//    }
//    if (check(p, m)) {
//        cout << compute(p, m, k) << '\n';
//    } else {
//        cout << 0 << '\n';
//    }
//    return 0;
//}