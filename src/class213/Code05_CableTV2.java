package class213;

// 有线电视网络，C++版
// 一共p个点，m条无向边，点编号从0到p-1，边格式为"(u,v)"，u < v
// 如果破坏一个点，那么和该点相连的所有边都会失效
// 希望破坏若干个点，使得剩下的点中，至少有两个点是不连通的
// 打印最少需要破坏的点数，如果原图不连通打印0
// 如果无论怎么破坏，剩余的图都连通，打印p
// 特别规定，没有点的图和只有一个点的图是连通的
// 可能包含多组测试数据，测试组数会给出，最多20组
// 0 <= p <= 50
// 测试链接 : https://www.luogu.com.cn/problem/SP300
// 测试链接 : https://www.spoj.com/problems/CABLETV/
// 如下实现是C++的版本，C++版本和java版本逻辑完全一样
// 提交如下代码，可以通过所有测试用例

//#include <bits/stdc++.h>
//
//using namespace std;
//
//const int MAXN = 101;
//const int MAXM = 3001;
//int INF = 1 << 30;
//int p, m, n;
//
//bool graph[MAXN][MAXN];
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
//int compute() {
//    int ans = p;
//    for (int i = 1; i <= p; i++) {
//        for (int j = i + 1; j <= p; j++) {
//            if (!graph[i][j]) {
//                for (int e = 2; e <= cntg; e += 2) {
//                    limit[e] += limit[e ^ 1];
//                    limit[e ^ 1] = 0;
//                }
//                ans = min(ans, maxflow(i + p, j));
//                if (ans == 0) {
//                    return 0;
//                }
//            }
//        }
//    }
//    return ans;
//}
//
//int main() {
//    ios::sync_with_stdio(false);
//    cin.tie(nullptr);
//    int test;
//    cin >> test;
//    for (int c = 1; c <= test; c++) {
//        cin >> p >> m;
//        n = p << 1;
//        cntg = 1;
//        for (int i = 1; i <= p; i++) {
//            for (int j = 1; j <= p; j++) {
//                graph[i][j] = false;
//            }
//        }
//        for (int i = 1; i <= n; i++) {
//            head[i] = 0;
//        }
//        for (int i = 1; i <= p; i++) {
//            addEdge(i, i + p, 1);
//            addEdge(i + p, i, 0);
//        }
//        for (int i = 1, u, v; i <= m; i++) {
//            char cha;
//            cin >> cha >> u >> cha >> v >> cha;
//            u++;
//            v++;
//            if (!graph[u][v]) {
//                graph[u][v] = true;
//                graph[v][u] = true;
//                addEdge(u + p, v, INF);
//                addEdge(v, u + p, 0);
//                addEdge(v + p, u, INF);
//                addEdge(u, v + p, 0);
//            }
//        }
//        cout << compute() << '\n';
//    }
//    return 0;
//}