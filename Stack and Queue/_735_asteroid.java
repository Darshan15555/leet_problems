// File: 735_asteroid.java

import java.util.*;

public class _735_asteroid {
    public int[] asteroidCollision(int[] asteroids) {
        // Stack to keep track of surviving asteroids
        Stack<Integer> st = new Stack<>();

        // Traverse through each asteroid
        for (int a : asteroids) {

            if (a > 0) {
                // Case 1: Positive asteroid → moving right → always safe
                st.push(a);
            } else {
                // Case 2: Negative asteroid → moving left → may collide
                while (!st.isEmpty() && st.peek() > 0 && st.peek() < Math.abs(a)) {
                    // Top is smaller than |a| → top asteroid destroyed
                    st.pop();
                }

                if (!st.isEmpty() && st.peek() > 0 && st.peek() == Math.abs(a)) {
                    // Case 2a: Both same size → destroy both
                    st.pop();
                } else if (st.isEmpty() || st.peek() < 0) {
                    // Case 2b: No collision (stack empty or top is negative)
                    st.push(a);
                }
                // Else: top is bigger → current asteroid destroyed → do nothing
            }
        }

        // Convert stack to array (LIFO → need reverse order)
        int[] ans = new int[st.size()];
        int i = st.size();
        while (i - 1 >= 0) {
            ans[i - 1] = st.pop();
            i--;
        }

        return ans;
    }

    public static void main(String[] args) {
        _735_asteroid obj = new _735_asteroid();

        int[] case1 = {5, 10, -5};
        System.out.println(Arrays.toString(obj.asteroidCollision(case1))); // [5, 10]

        int[] case2 = {8, -8};
        System.out.println(Arrays.toString(obj.asteroidCollision(case2))); // []

        int[] case3 = {10, 2, -5};
        System.out.println(Arrays.toString(obj.asteroidCollision(case3))); // [10]

        int[] case4 = {-2, -1, 1, 2};
        System.out.println(Arrays.toString(obj.asteroidCollision(case4))); // [-2, -1, 1, 2]
    }
}
