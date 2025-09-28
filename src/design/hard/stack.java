package design.hard;
import java.util.Stack;

public class stack {
}


// 1️⃣ Min Stack
class MinStack {
    private Stack<Integer> stack = new Stack<>();
    private Stack<Integer> minStack = new Stack<>();

    public void push(int x) {
        stack.push(x);
        if (minStack.isEmpty() || x <= minStack.peek()) minStack.push(x);
    }

    public void pop() {
        int val = stack.pop();
        if (val == minStack.peek()) minStack.pop();
    }

    public int top() { return stack.peek(); }
    public int getMin() { return minStack.peek(); }
}

// 2️⃣ Max Stack
class MaxStack {
    private Stack<Integer> stack = new Stack<>();
    private Stack<Integer> maxStack = new Stack<>();

    public void push(int x) {
        stack.push(x);
        if (maxStack.isEmpty() || x >= maxStack.peek()) maxStack.push(x);
    }

    public void pop() {
        int val = stack.pop();
        if (val == maxStack.peek()) maxStack.pop();
    }

    public int top() { return stack.peek(); }
    public int getMax() { return maxStack.peek(); }
}

// 3️⃣ Stack with getMiddle()
class DLLNode {
    int data;
    DLLNode prev, next;
    DLLNode(int data) { this.data = data; }
}

class StackWithMiddle {
    private DLLNode head, mid;
    private int count;

    public void push(int x) {
        DLLNode node = new DLLNode(x);
        node.next = head;
        if (head != null) head.prev = node;
        head = node;
        count++;
        if (count == 1) mid = head;
        else if (count % 2 == 0) mid = mid.prev;
    }

    public int pop() {
        if (count == 0) throw new RuntimeException("Stack is empty");
        int val = head.data;
        head = head.next;
        if (head != null) head.prev = null;
        count--;
        if (count % 2 == 1 && mid != null) mid = mid.next;
        return val;
    }

    public int getMiddle() {
        if (mid == null) throw new RuntimeException("Stack is empty");
        return mid.data;
    }
}

// 4️⃣ Queue using 2 Stacks
class QueueUsingStacks {
    private Stack<Integer> s1 = new Stack<>();
    private Stack<Integer> s2 = new Stack<>();

    public void enqueue(int x) { s1.push(x); }

    public int dequeue() {
        if (s2.isEmpty()) {
            while (!s1.isEmpty()) s2.push(s1.pop());
        }
        if (s2.isEmpty()) throw new RuntimeException("Queue is empty");
        return s2.pop();
    }
}

// 5️⃣ Circular / Deque Queue
class CircularQueue {
    private int[] arr;
    private int front, rear, size, capacity;

    public CircularQueue(int k) {
        capacity = k;
        arr = new int[k];
        front = 0;
        rear = -1;
        size = 0;
    }

    public void insertRear(int value) {
        if (size == capacity) throw new RuntimeException("Queue is full");
        rear = (rear + 1) % capacity;
        arr[rear] = value;
        size++;
    }

    public void insertFront(int value) {
        if (size == capacity) throw new RuntimeException("Queue is full");
        front = (front - 1 + capacity) % capacity;
        arr[front] = value;
        size++;
    }

    public int deleteFront() {
        if (size == 0) throw new RuntimeException("Queue is empty");
        int val = arr[front];
        front = (front + 1) % capacity;
        size--;
        return val;
    }

    public int deleteRear() {
        if (size == 0) throw new RuntimeException("Queue is empty");
        int val = arr[rear];
        rear = (rear - 1 + capacity) % capacity;
        size--;
        return val;
    }

    public int getFront() { if(size==0) throw new RuntimeException("Empty"); return arr[front]; }
    public int getRear() { if(size==0) throw new RuntimeException("Empty"); return arr[rear]; }
    public boolean isEmpty() { return size == 0; }
    public boolean isFull() { return size == capacity; }
}

// ✅ Demo Main
class StackQueueDemo {
    public static void main(String[] args) {
        System.out.println("==== MinStack Demo ====");
        MinStack minStack = new MinStack();
        minStack.push(3); minStack.push(5); minStack.push(2);
        System.out.println("Min: " + minStack.getMin()); // 2
        minStack.pop();
        System.out.println("Min after pop: " + minStack.getMin()); // 3

        System.out.println("\n==== MaxStack Demo ====");
        MaxStack maxStack = new MaxStack();
        maxStack.push(1); maxStack.push(4); maxStack.push(2);
        System.out.println("Max: " + maxStack.getMax()); // 4
        maxStack.pop();
        System.out.println("Max after pop: " + maxStack.getMax()); // 4

        System.out.println("\n==== StackWithMiddle Demo ====");
        StackWithMiddle stackMid = new StackWithMiddle();
        stackMid.push(10); stackMid.push(20); stackMid.push(30);
        System.out.println("Middle: " + stackMid.getMiddle()); // 20
        stackMid.pop();
        System.out.println("Middle after pop: " + stackMid.getMiddle()); // 10

        System.out.println("\n==== QueueUsingStacks Demo ====");
        QueueUsingStacks queueStacks = new QueueUsingStacks();
        queueStacks.enqueue(1); queueStacks.enqueue(2); queueStacks.enqueue(3);
        System.out.println("Dequeue: " + queueStacks.dequeue()); // 1
        System.out.println("Dequeue: " + queueStacks.dequeue()); // 2

        System.out.println("\n==== CircularQueue Demo ====");
        CircularQueue cq = new CircularQueue(3);
        cq.insertRear(1); cq.insertRear(2); cq.insertFront(0);
        System.out.println("Front: " + cq.getFront()); // 0
        System.out.println("Rear: " + cq.getRear());   // 2
        cq.deleteFront();
        System.out.println("Front after delete: " + cq.getFront()); // 1
    }
}

