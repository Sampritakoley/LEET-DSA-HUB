
class Solution {

    public int minMutation(
        String startGene,
        String endGene,
        String[] bank
    ) {

        Set<String> bankSet = new HashSet<>();

        for (String gene : bank) {
            bankSet.add(gene);
        }

        if (!bankSet.contains(endGene)) {
            return -1;
        }

        Queue<String> queue = new LinkedList<>();
        Set<String> visited = new HashSet<>();

        queue.offer(startGene);
        visited.add(startGene);

        char[] choices = {'A', 'C', 'G', 'T'};

        int steps = 0;

        while (!queue.isEmpty()) {

            int size = queue.size();

            for (int i = 0; i < size; i++) {

                String current = queue.poll();

                if (current.equals(endGene)) {
                    return steps;
                }

                char[] gene = current.toCharArray();

                for (int j = 0; j < gene.length; j++) {

                    char original = gene[j];

                    for (char ch : choices) {

                        if (ch == original) {
                            continue;
                        }

                        gene[j] = ch;

                        String next = new String(gene);

                        if (bankSet.contains(next)
                                && !visited.contains(next)) {

                            visited.add(next);
                            queue.offer(next);
                        }
                    }
                    gene[j] = original;
                }
            }

            steps++;
        }

        return -1;
    }
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna