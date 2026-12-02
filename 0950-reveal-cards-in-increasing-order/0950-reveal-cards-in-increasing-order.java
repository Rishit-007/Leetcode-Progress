import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

class Solution {
    public int[] deckRevealedIncreasing(int[] deck) {
        int n = deck.length;
        Arrays.sort(deck);
        
        Deque<Integer> indices = new ArrayDeque<>();
        for (int i = 0; i < n; i++) {
            indices.offer(i);
        }
        
        int[] result = new int[n];
        for (int card : deck) {
            result[indices.poll()] = card;
            if (!indices.isEmpty()) {
                indices.offer(indices.poll());
            }
        }
        
        return result;
    }
}
