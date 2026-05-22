public class DoublyNode {
    int iData;
    public DoublyNode previous;
    public DoublyNode next;
    
    public DoublyNode(int data){
        iData=data;
        next=previous=null;
    }
}
