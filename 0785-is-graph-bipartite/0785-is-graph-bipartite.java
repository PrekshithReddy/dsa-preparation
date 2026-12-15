class Solution {
public boolean isBipartite(int[][] graph){
int n = graph.length;
int[] color = new int[n];
for (int i = 0; i < n; i++) {
if (color[i] == 0) {
if (!dfs(i, 1, graph, color)) {
return false;
}
}
}
return true;
}
public boolean dfs(int node, int currentColor, int[][] graph, int[] color) {
color[node] = currentColor;
for (int adj: graph [node])
{
if (color[adj] == 0) {
if (!dfs(adj, -currentColor, graph, color)) {
return false;
}
}
else if (color[adj] == currentColor) {
return false;
}
}
return true;
}
}