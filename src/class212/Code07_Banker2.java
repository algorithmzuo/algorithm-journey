package class212;

// 银行家，C++版
// 一共有b个箱子，给定数组coin，coin[i]表示i号箱子的初始金币数
// 一共有k个客户，按编号从1到k依次到达，每个客户给定的数据如下
// 数据格式 siz <给出siz个箱子的编号> need
// 表示客户能使用的箱子数量，这些箱子的编号，这个客户的取款需求
// 客户能在这些箱子中取款，金币充足则取走need枚，不充足则取走全部剩余
// 每个客户离开前，可以在这些箱子之间任意分配剩余金币
// 求所有客户取走的金币总数最大是多少，题目保证答案不超过100000
// 1 <= b <= 2500    1 <= k <= 600    0 <= 初始金币数、取款需求 <= 10000 
// 测试链接 : https://www.luogu.com.cn/problem/P4638
// 如下实现是C++的版本，C++版本和java版本逻辑完全一样
// 提交如下代码，可以通过所有测试用例

//#include <bits/stdc++.h>
//
//using namespace std;
//
//const int MAXB = 3001;
//const int MAXN = 701;
//const int MAXM = 200001;
//int INF = 1 << 30;
//int n;
//
//int coin[MAXB];
//
//int lastCustomer[MAXB];
//
//bool linked[MAXN][MAXN];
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
//    int b, k;
//    cin >> b >> k;
//    n = k;
//    int s = ++n;
//    int t = ++n;
//    cntg = 1;
//    for (int i = 1; i <= b; i++) {
//        cin >> coin[i];
//    }
//    for (int i = 1, siz, box, need, pre; i <= k; i++) {
//        cin >> siz;
//        for (int j = 1; j <= siz; j++) {
//            cin >> box;
//            pre = lastCustomer[box];
//            if (pre == 0) {
//                addEdge(s, i, coin[box]);
//                addEdge(i, s, 0);
//            } else if (!linked[pre][i]) {
//                linked[pre][i] = true;
//                addEdge(pre, i, INF);
//                addEdge(i, pre, 0);
//            }
//            lastCustomer[box] = i;
//        }
//        cin >> need;
//        addEdge(i, t, need);
//        addEdge(t, i, 0);
//    }
//    cout << maxflow(s, t) << '\n';
//    return 0;
//}