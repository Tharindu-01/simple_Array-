public class Main {
    public static void main(String[] args) {
        DoublyLinkedList list = new DoublyLinkedList();
        
        list.AddtoHead(30);
        list.AddtoHead(20);
        list.AddtoHead(10);
        list.AddtoTail(40);
        list.AddtoTail(50);
        list.AddtoTail(60);
        
        list.PtintHtoT();
        list.PrintTtoH();
        
        list.RemoveFromHead();
        list.RemoveFromTail();
        
    }
    
   
    
}