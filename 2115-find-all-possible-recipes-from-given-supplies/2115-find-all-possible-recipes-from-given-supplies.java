
class Solution {

    public List<String> findAllRecipes(
        String[] recipes,
        List<List<String>> ingredients,
        String[] supplies
    ) {

        Map<String, List<String>> graph = new HashMap<>();
        Map<String, Integer> indegree = new HashMap<>();

        for (int i = 0; i < recipes.length; i++) {

            String recipe = recipes[i];

            indegree.put(recipe, ingredients.get(i).size());

            for (String ingredient : ingredients.get(i)) {

                graph.computeIfAbsent(
                    ingredient,
                    k -> new ArrayList<>()
                ).add(recipe);
            }
        }
        Queue<String> queue = new LinkedList<>();

        for (String supply : supplies) {
            queue.offer(supply);
        }
        List<String> answer = new ArrayList<>();
        while (!queue.isEmpty()) {
            String ingredient = queue.poll();
            for (String recipe :graph.getOrDefault(ingredient,Collections.emptyList())) {
                indegree.put(recipe,indegree.get(recipe) - 1);
                if (indegree.get(recipe) == 0) {

                    answer.add(recipe);
                    queue.offer(recipe);
                }
            }
        }

        return answer;
    }
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna