package array;

public class DoublyLinkedList<T> {
    // 内部节点类
    private static class Node<T> {
        T data;
        Node<T> prev; // 前驱
        Node<T> next; // 后继

        public Node(T data) {
            this.data = data;
            this.prev = null;
            this.next = null;
        }
    }

    private Node<T> head; // 头节点
    private Node<T> tail; // 尾节点
    private int size;

    public DoublyLinkedList() {
        head = null;
        tail = null;
        size = 0;
    }

    // 尾部添加元素
    public void addLast(T data) {
        Node<T> newNode = new Node<>(data);
        if (size == 0) {
            // 空链表，头尾都是新节点
            head = newNode;
            tail = newNode;
        } else {
            newNode.prev = tail;
            tail.next = newNode;
            tail = newNode;
        }
        size++;
    }

    // 删除尾部节点
    public T removeLast() {
        if (size == 0) return null;
        Node<T> removeNode = tail;
        if (size == 1) {
            head = null;
            tail = null;
        } else {
            tail = tail.prev; // 尾指针前移
            tail.next = null;
        }
        size--;
        return removeNode.data;
    }

    // 正向遍历：从头走到尾
    public void printForward() {
        Node<T> cur = head;
        while (cur != null) {
            System.out.print(cur.data + " ");
            cur = cur.next;
        }
        System.out.println();
    }

    // 反向遍历：从尾走到头（双向链表独有）
    public void printBackward() {
        Node<T> cur = tail;
        while (cur != null) {
            System.out.print(cur.data + " ");
            cur = cur.prev;
        }
        System.out.println();
    }

    public int size() {
        return size;
    }

    public static void main(String[] args) {
        DoublyLinkedList<String> list = new DoublyLinkedList<>();
        list.addLast("A");
        list.addLast("B");
        list.addLast("C");

        System.out.println("正向遍历：");
        list.printForward(); // A B C

        System.out.println("反向遍历：");
        list.printBackward(); // C B A

        list.removeLast();
        System.out.println("删除尾部后正向：");
        list.printForward(); // A B
    }
}

