package class211;

// 最长不下降子序列问题，C++版
// 给定长度为k的数组arr，下标1~k，打印以下三个问题的答案
// 1，求最长不下降子序列的长度x
// 2，每个位置最多使用一次，求最多能同时取出多少个长度为x的不同的不下降子序列
// 3，位置1和位置k可以被不同子序列重复使用，其他位置仍然最多使用一次，
//    求最多能同时取出多少个长度为x的不同的不下降子序列
// 两个子序列只要有一个所选的下标不同，就算不同的子序列
// 1 <= k <= 500
// 测试链接 : https://www.luogu.com.cn/problem/P2766
// 如下实现是C++的版本，C++版本和java版本逻辑完全一样
// 提交如下代码，可以通过所有测试用例

//#include <bits/stdc++.h>
//
//using namespace std;
//
//const int MAXK = 501;
//const int MAXN = 2001;
//const int MAXM = 100001;
//int INF = 1 << 30;
//int n;
//
//int arr[MAXK];
//int dp[MAXK];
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
//int compute1(int k) {
//    int ans = 0;
//    for (int i = 1; i <= k; i++) {
//        dp[i] = 1;
//        for (int j = 1; j < i; j++) {
//            if (arr[j] <= arr[i]) {
//                dp[i] = max(dp[i], dp[j] + 1);
//            }
//        }
//        ans = max(ans, dp[i]);
//    }
//    return ans;
//}
//
//int compute2(int x, int k, int s, int t) {
//    for (int i = 1; i <= k; i++) {
//        addEdge(i, k + i, 1);
//        addEdge(k + i, i, 0);
//        if (dp[i] == 1) {
//            addEdge(s, i, INF);
//            addEdge(i, s, 0);
//        }
//        if (dp[i] == x) {
//            addEdge(k + i, t, INF);
//            addEdge(t, k + i, 0);
//        }
//        for (int j = 1; j < i; j++) {
//            if (arr[j] <= arr[i] && dp[j] + 1 == dp[i]) {
//                addEdge(k + j, i, INF);
//                addEdge(i, k + j, 0);
//            }
//        }
//    }
//    return (int) maxflow(s, t);
//}
//
//int compute3(int ans1, int ans2, int k, int s, int t) {
//    if (ans1 >= 3 || arr[1] > arr[k]) {
//        addEdge(1, k + 1, INF);
//        addEdge(k + 1, 1, 0);
//        addEdge(k, k + k, INF);
//        addEdge(k + k, k, 0);
//        return ans2 + maxflow(s, t);
//    }
//    return k - 1;
//}
//
//int main() {
//    ios::sync_with_stdio(false);
//    cin.tie(nullptr);
//    int k;
//    cin >> k;
//    for (int i = 1; i <= k; i++) {
//        cin >> arr[i];
//    }
//    int ans1, ans2, ans3;
//    ans1 = compute1(k);
//    if (ans1 == 1) {
//        ans2 = ans3 = k;
//    } else {
//        n = k << 1;
//        int s = ++n;
//        int t = ++n;
//        cntg = 1;
//        ans2 = compute2(ans1, k, s, t);
//        ans3 = compute3(ans1, ans2, k, s, t);
//    }
//    cout << ans1 << '\n';
//    cout << ans2 << '\n';
//    cout << ans3 << '\n';
//    return 0;
//}