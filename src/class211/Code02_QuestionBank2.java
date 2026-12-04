package class211;

// 试题库，C++版
// 一共k种题型，q道题目，希望出一份试卷，具体要求如下
// 1，每种题型都要恰好选够给定的题目数量
// 2，每道题目给定所属的题目类型，可能属于一种或多种题型
// 3，每道题目如果选用，在试卷中不能重复出现，并且只计入一种题型
// 如果无解打印"No Solution!"，如果有解，输出k行
// 第i行的打印为 "i: <打印题型i的题目编号，编号之间用空格分隔>"
// 如果有多个满足要求的方案，只要输出一个方案
// 2 <= k <= 20
// k <= q <= 1000
// 测试链接 : https://www.luogu.com.cn/problem/P2763
// 如下实现是C++的版本，C++版本和java版本逻辑完全一样
// 提交如下代码，可以通过所有测试用例

//#include <bits/stdc++.h>
//
//using namespace std;
//
//const int MAXN = 2001;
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
//    int k, q;
//    cin >> k >> q;
//    n = k + q;
//    int s = ++n;
//    int t = ++n;
//    cntg = 1;
//    int sum = 0;
//    for (int i = 1, need; i <= k; i++) {
//        cin >> need;
//        sum += need;
//        addEdge(s, i, need);
//        addEdge(i, s, 0);
//    }
//    for (int i = 1, p; i <= q; i++) {
//        addEdge(i + k, t, 1);
//        addEdge(t, i + k, 0);
//        cin >> p;
//        for (int j = 1, u; j <= p; j++) {
//            cin >> u;
//            addEdge(u, i + k, 1);
//            addEdge(i + k, u, 0);
//        }
//    }
//    if (maxflow(s, t) != sum) {
//        cout << "No Solution!" << '\n';
//    } else {
//        for (int i = 1; i <= k; i++) {
//            cout << i << ": ";
//            for (int e = head[i]; e > 0; e = nxt[e]) {
//                int v = to[e];
//                int problem = v - k;
//                if (problem >= 1 && problem <= q && limit[e ^ 1] > 0) {
//                    cout << problem << ' ';
//                }
//            }
//            cout << '\n';
//        }
//    }
//    return 0;
//}