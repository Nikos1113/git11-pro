public class StackApp {
    static int top = -1;
    static int[] stack = new int[10];
    

    public static void main(String[] args) {
        push(10);
        push(20);
        push(30);
        push(55);
        pop();

        for(int i = top; i > 0; --i) {
            System.out.println(stack[i]);
        }

        System.out.println();
    }

    public static boolean isStackEmpty(int[] stack) {
        return stack == null || top == -1;
    }

    public static void push(int value) {
        if (top != stack.length) {
            ++top;
            stack[top] = value;
        }

    }

    public static void pop() {
        int value = 0;
        if (!isStackEmpty(stack)) {
            stack[top--] = value;
        }
    }
}
