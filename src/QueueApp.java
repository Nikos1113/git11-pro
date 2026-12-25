public class QueueApp {
    static int[] queue = new int[10];
    static int top = 0;



    public static void main(String[] args) {
        enqueue(10);
        enqueue(35);
        enqueue(21);
        deque();
        deque();

        for(int i = 0; i < top; ++i) {
            System.out.println(queue[i]);
        }

    }

    public static void enqueue(int value) {
        if (top != queue.length) {
            queue[top++] = value;
        }

    }

    public static void deque() {
        if (top != 0 && queue != null) {
            int value = queue[0];

            for(int i = 0; i < top - 1; ++i) {
                queue[i] = queue[i + 1];
            }

            --top;
        }
    }
}