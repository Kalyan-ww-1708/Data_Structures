package DoubleLinkedList;

public class Creation {
    public static void main(String[] args) {
        
    }
}

class DoubleLinkedList<T>{

    private Node<T> head;
    private Node<T> tail;

    public void insert(T data){

        Node<T> new_node = new Node<>(data);
        if(head == null){
            head = new_node;
            tail = new_node;
            return;
        }
        tail.next = new_node;
        new_node.prev = tail;
        tail = new_node;
    }
    public void insert_first(T data){
        Node<T>  new_node = new Node<>(data);
        if(head == null){
            head = tail = new_node;
            return;
        }
        new_node.next = head;
        head.prev = new_node;
        head = new_node;
    }
    public void insert_last(T data){ 
        Node<T> new_node = new Node<>(data);
        if(head == null){
            head = new_node;
            tail = new_node;
            return;
        }
        /*Without tail */
        // Node<T> temp = head;
        // while(temp.next != null){
        //     temp = temp.next;
        // }
        // temp.next = new_node;
        // new_node.prev =temp;
        /*With tail */
        tail.next = new_node;
        new_node.prev = tail;
        tail = new_node;
    }

    public void insert_at_index(T data, int index){
        if(index < 0 || index > size()){
            System.out.println("Index out of bound");
            return;
        }
        Node<T> new_node = new Node<>(data);
        if(index == 0){
            insert_first(data);
            return;
        }
        if(index == size()){
            insert_last(data);
            return;
        }
        Node<T> temp = head;
        for(int i=0;i< index - 1;i++){
            temp = temp.next;
        }
        new_node.next = temp.next;
        new_node.prev = temp;
        temp.next.prev = new_node; 
        temp.next = new_node;
    }
    public T delete_first(){
        if(head == null ){
            return null;
        }
        T value = head.data;
        if(head.next == null){
            head = null;
            tail = null; 
            return value; 
        }
        head = head.next;
        head.prev = null;
        return value;
    }
    public T delete_last(){
        // Using tail 
        if(head == null){
            return null;
            //System.out.println("No elements");
        }
        T value = tail.data;
        if(head.next == null){
            head = tail = null;
            return value;
        }
        tail = tail.prev;
        tail.next = null;
        return value;
    }
    public T delete_at_index(int index){
        if(index < 0 || index > size() - 1){
            return null;
        }
        if(index == 0) return delete_first();
        if(index == size()-1) return delete_last();

        Node<T> temp = head;
        for(int i=0;i< index - 1;i++){
            temp = temp.next;
        }
        T value = temp.next.data;
        temp.next = temp.next.next;
        temp.next.prev = temp;
        return value;
    }

    public void printLL(){
        if(head == null){
            System.out.println("LinkedList is Empty");
            return;
        }
        Node<T> temp = head;
        while(temp!= null){
            System.out.println(temp.data);
            temp = temp.next;
        }
    }

    public int size() {
        Node<T> temp = head;
        int count = 0;
        while(temp != null){
            count++;
            temp = temp.next;
        }
        return count;
    }

    public boolean isEmpty(){
        return head == null;
    }
}
