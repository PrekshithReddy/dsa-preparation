class Solution {
    public double[] calcEquation(
        List<List<String>> equations,
        double[] values,
        List<List<String>> queries
    ) {
        Map<String, Map<String, Double>> graph = new HashMap<>();

        for (int i = 0; i < equations.size(); i++) {
            String a = equations.get(i).get(0);
            String b = equations.get(i).get(1);
            double val = values[i];

            graph.putIfAbsent(a, new HashMap<>());
            graph.putIfAbsent(b, new HashMap<>());

            graph.get(a).put(b, val);
            graph.get(b).put(a, 1.0 / val);
        }

        double[] ans = new double[queries.size()];

        for (int i = 0; i < queries.size(); i++) {
            String a = queries.get(i).get(0);
            String b = queries.get(i).get(1);

            if (!graph.containsKey(a) || !graph.containsKey(b)) {
                ans[i] = -1.0;
            } else {
                ans[i] = dfs(a, b, 1.0, graph, new HashSet<>());
            }
        }

        return ans;
    }

    double dfs(
        String curr,
        String target,
        double product,
        Map<String, Map<String, Double>> graph,
        Set<String> visited
    ) {
        if (curr.equals(target)) return product;

        visited.add(curr);

        for (String next : graph.get(curr).keySet()) {
            if (!visited.contains(next)) {
                double result = dfs(
                    next, target,
                    product * graph.get(curr).get(next),
                    graph, visited
                );

                if (result != -1.0) return result;
            }
        }

        return -1.0;
    }
}