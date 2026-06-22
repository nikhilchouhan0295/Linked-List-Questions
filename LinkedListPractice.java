class Node{
    int data;
    Node next;

    Node(int data1, Node next1){
        this.data = data1;
        this.next = next1;
    }

    Node(int data2){
        this.data = data2;
        this.next = null;
    }
}

public class LinkedListPractice {
    public static void main(String[] args) {
        int[] arr = {2, 5, 6, 8};
        Node node = new Node(arr[0], arr[2]);
        System.out.println(node.data+" "+node.next);
    }
}
