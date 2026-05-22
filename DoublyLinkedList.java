public class DoublyLinkedList {
    DoublyNode head;
    DoublyNode tail;
    
    public DoublyLinkedList() {
        head=tail=null;
    }
    public boolean IsEmpty(){
        return head==null;
    }
    public void AddtoHead(int data){
        DoublyNode newNode= new DoublyNode (data);
        if (IsEmpty()){
            head=tail=newNode;
            
        }
        else { 
            newNode.next=head;
            head.previous = newNode;
            head=newNode;
      
    }
    }
    public void AddtoTail(int data){
        DoublyNode newNode= new DoublyNode (data);
        if (IsEmpty()){
            head=tail=newNode;
            
        }
        else { 
            tail.next=newNode;
            newNode.previous = tail;
            tail=newNode;
      
    }
    }
    public void PtintHtoT(){
        System.out.println("Head to Tail");
        DoublyNode current = head;
        while (current != null){
            System.out.println(current.iData +"");
            current = current.next;
        }
        
        System.out.println(" ");
    }
    
    public void PrintTtoH(){
        System.out.println("Tail to Head");
        DoublyNode current = tail;
        while (current != null){
            System.out.println(current.iData +"");
            current = current.previous; 
        }
        System.out.println(" ");
    }
    
    public void RemoveFromHead(){
        if(IsEmpty()){
            System.out.println("Empty List ...");
            
        }
        if(head == tail){
            head = tail =null;
        }
        else{
            head = head.next;
            head.previous =null;
        }
    }
    
    public void RemoveFromTail(){
        if(IsEmpty()){
            System.out.println("Empty List ...");
            
        }
        if(head == tail){
            head = tail =null;
        }
        else{
           tail=tail.previous;
            tail.next =null;
        }
    }
    
    

}
