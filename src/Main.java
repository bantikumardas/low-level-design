import java.util.*;
import java.util.stream.Stream;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

    }
    class Solution {

        public List<List<Integer>> allTopoSort(int n, int[][] edges) {

            List<List<Integer>> adj = new ArrayList<>();
            List<List<Integer>> ans = new ArrayList<>();

            int[] indegree = new int[n];
            boolean[] visited = new boolean[n];

            for (int i = 0; i < n; i++) {
                adj.add(new ArrayList<>());
            }

            for (int[] edge : edges) {
                int u = edge[0];
                int v = edge[1];

                adj.get(u).add(v);
                indegree[v]++;
            }

            fun(n, adj, indegree, visited, new ArrayList<>(), ans);

            return ans;
        }

        private void fun(int n, List<List<Integer>> adj,
                         int[] indegree, boolean[] visited,
                         List<Integer> temp,
                         List<List<Integer>> ans) {

            // Base case
            if (temp.size() == n) {
                ans.add(new ArrayList<>(temp));
                return;
            }

            for (int i = 0; i < n; i++) {

                if (!visited[i] && indegree[i] == 0) {

                    // Choose
                    visited[i] = true;
                    temp.add(i);

                    for (int neighbour : adj.get(i)) {
                        indegree[neighbour]--;
                    }

                    // Explore
                    fun(n, adj, indegree, visited, temp, ans);

                    // Backtrack
                    visited[i] = false;
                    temp.remove(temp.size() - 1);

                    for (int neighbour : adj.get(i)) {
                        indegree[neighbour]++;
                    }
                }
            }
        }
    }
}
