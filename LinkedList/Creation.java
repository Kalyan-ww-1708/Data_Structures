package LinkedList;

public class Creation {
    public static void main(String[] args) {
        SingleLinkedList<Integer> sl = new SingleLinkedList<>();
        sl.printLL();
        sl.insert(10);
        sl.insert(20);
        sl.insert(50);
        sl.insert_first(5);
        sl.printLL();
        System.out.println("----------------------------");
        sl.insert_at_index(44, 0);
        sl.printLL();
        System.out.println("----------------------------");
        sl.reverse();
        sl.printLL();
        // Student s1 = new Student(1, "Kalyaan", 1230);
        // Student s2 = new Student(2, "Shashi", 1230);
        // Student s3 = new Student(4, "Keerthana", 1230);
        // Student s4 = new Student(3, "Ashish", 1230);

        // SingleLinkedList<Student>  sl = new SingleLinkedList<>();
        // sl.insert(s1);
        // sl.insert_at_index(s2, 1);
        // sl.insert(s3);
        // sl.printLL();
        // sl.insert_last(s4);
        
    }
}
class SingleLinkedList<T>{

    private Node<T> head;
    public void insert(T data){
         Node<T> new_node = new Node<>(data);
        if (head == null) {
            head = new_node;
            return;
        }

        Node<T> curr = head;
        while(curr.next !=null){
            curr = curr.next;
        }
        curr.next = new_node;
    }

    public void insert_first(T data){
        Node<T> new_node = new Node<>(data);
        new_node.next = head;
        head = new_node;
    }
    public void insert_at_index(T data,int index){
        /*
        This logic takes O (2n) time complexity there is another logic which would take only O(n)
        Refer delete_at_index for that logic 
        */
        Node<T> new_node = new Node<>(data);
         if(index < 0 || index > size()){
            System.out.println("Index is out of bound");
            return;
        }
        if(index == 0){
            insert_first(data);
            return;
        }
        Node<T> temp = head;
        for(int i=0 ; i < index-1;i++){
            temp = temp.next;
        }
        new_node.next = temp.next;
        temp.next = new_node;
    
    }
    public void insert_last(T data){
        Node<T> new_node = new Node<>(data);
        if(isEmpty()){
            head = new_node;
            return;
        }
        Node<T> temp = head;

        while (temp.next!=null){
            temp = temp.next;
        }
        temp.next = new_node;

    }

    public void printLL(){

        Node<T> temp = head;
        if(isEmpty()){
            System.out.println("LinkedList is Empty");
            return;
        }

        while(temp!= null){
            System.out.println(temp.data);
            temp = temp.next;
        }
    }
    public boolean isEmpty(){
        return head == null;
    }
    public int size(){
        Node<T> temp = head;
        int count = 0;
        while(temp!=null){
            count++;
            temp = temp.next;
        }
        return count;
    }

    public T delete_first(){
        if(isEmpty()){
           //System.out.println("No elements found in LinkedList");
            return null;
        }
        T value = head.data;
        head = head.next;
        return value;
    }
    public T delete_last(){
         if(isEmpty()){ //System.out.println("No elements found in LinkedList");
            return null;
        }
        if(head.next == null){
            T value = head.data;
            head = null;
            return value;
        }
        Node<T> temp = head;
        while(temp.next.next!=null){
            temp = temp.next;
        }
        T value = temp.next.data;
        temp.next = null;
        return value;
    }
    public T delete_at_index(int index){
        //Here is the login which runs with O(n) time complexity
        int size = size();
        if(index < 0 || index >= size){
        return null;
    }
        if(index == 0){
            return delete_first();
        }
        if(index == size - 1){
            return delete_last();
        }
        Node<T> temp = head;
        int count = 0;
        while(temp!=null && count < index - 1 ){
            count++;
            temp = temp.next;
        }
        
    if(temp.next == null){
        return null; 
    }

    if(temp.next.next == null){
        return delete_last();
    }
    T value = temp.next.data;
    temp.next = temp.next.next;
    return value;

    }
    public void reverse(){
        Node<T> prev = null;
        Node<T> curr = head;
        Node<T> temp = curr.next;

        while(curr!=null){
            temp = curr.next;
            curr.next = prev;
            prev = curr;
            curr = temp;
        }
        head = prev;
    }
}

class Student{
    int rno;
    String name;
    double marks;

    public Student(int rno,String Name,double marks ){
        this.rno = rno;
        this.marks = marks;
        this.name = name;
    }
    
}