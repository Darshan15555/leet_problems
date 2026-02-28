import java.util.Stack;

// Class that implements a stack with O(1) time for getMin()
class MinStack {
    Stack<Long> st;   // stack to hold values (and modified values for tracking min)
    Long min;         // variable to store current minimum

    // Constructor
    public MinStack() {
        st = new Stack<Long>();
        min = Long.MAX_VALUE; // initially no elements, so set min to max
    }

    // Push operation
    public void push(int val) {
        Long value = Long.valueOf(val);

        if (st.isEmpty()) {
            // If stack is empty, initialize min with the first value
            min = value;
            st.push(value);
        } else {
            if (value >= min) {
                // Normal push if value is greater than current min
                st.push(value);
            } else {
                // Store a modified value (2*value - min) to encode previous min
                st.push(2 * value - min);
                min = value; // update min to the new smaller value
            }
        }
    }

    // Pop operation
    public void pop() {
        if (st.isEmpty()) return;

        Long val = st.pop();

        if (val < min) {
            // If popped value is less than current min,
            // it means it was a special encoded value
            // Restore the previous min
            min = 2 * min - val;
        }
    }

    // Top operation
    public int top() {
        Long value = st.peek();

        if (value < min) {
            // If encoded value, return current min
            return min.intValue();
        } else {
            return value.intValue();
        }
    }

    // Get minimum element in stack
    public int getMin() {
        return min.intValue();
    }
}

// Test class with main method
public class _155_min_stack {
    public static void main(String[] args) {
        MinStack ms = new MinStack();

        // Push values
        ms.push(5);
        ms.push(2);
        ms.push(8);
        ms.push(1);

        // Display operations
        System.out.println("Current Min: " + ms.getMin()); // 1
        System.out.println("Top Element: " + ms.top());    // 1

        ms.pop(); // remove 1
        System.out.println("After popping 1:");
        System.out.println("Current Min: " + ms.getMin()); // 2
        System.out.println("Top Element: " + ms.top());    // 8

        ms.pop(); // remove 8
        System.out.println("After popping 8:");
        System.out.println("Current Min: " + ms.getMin()); // 2
        System.out.println("Top Element: " + ms.top());    // 2
    }
}
