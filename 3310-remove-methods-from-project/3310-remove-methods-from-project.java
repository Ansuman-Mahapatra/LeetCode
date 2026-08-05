class Solution {
    public List<Integer> remainingMethods(int n, int k, int[][] invocations) {
        
        // Build graph
        List<List<Integer>> graph = new ArrayList<>();
        
        for (int i = 0; i < n; i++) {
            graph.add(new ArrayList<>());
        }
        
        for (int[] edge : invocations) {
            graph.get(edge[0]).add(edge[1]);
        }
        
        // Find suspicious methods
        boolean[] suspicious = new boolean[n];
        Queue<Integer> queue = new LinkedList<>();
        
        queue.offer(k);
        suspicious[k] = true;
        
        while (!queue.isEmpty()) {
            int curr = queue.poll();
            
            for (int next : graph.get(curr)) {
                if (!suspicious[next]) {
                    suspicious[next] = true;
                    queue.offer(next);
                }
            }
        }
        
        // Check if any non-suspicious method invokes
        // a suspicious method
        for (int[] edge : invocations) {
            int from = edge[0];
            int to = edge[1];
            
            if (!suspicious[from] && suspicious[to]) {
                // Cannot remove suspicious methods
                List<Integer> result = new ArrayList<>();
                
                for (int i = 0; i < n; i++) {
                    result.add(i);
                }
                
                return result;
            }
        }
        
        // Safe to remove all suspicious methods
        List<Integer> result = new ArrayList<>();
        
        for (int i = 0; i < n; i++) {
            if (!suspicious[i]) {
                result.add(i);
            }
        }
        
        return result;
    }
}