import java.util.Scanner;

public class   ListNode  {
    Scanner sc=new Scanner(System.in);
    public static   ListNode  head;


    public double data;
     ListNode next;
    public   ListNode (double val){
        this.data=val;
        this.next=null;
    }

    public static void display(){
         ListNode curr=head;
        while(curr!=null){
            System.out.println(curr.data);
            curr= curr.next;
        }

    }
    public  static void InsertAtFront(double val){
         ListNode first=head;

        head= new   ListNode (val);
        head.next=first;
    }
    public  static void DeleteAtFront(){
         ListNode first=head.next;
        head=first;
    }

    public static void InsertAtEnd(double val){
         ListNode curr=head;
        while(curr!=null){

            curr= curr.next;
            if(curr.next==null){
                curr.next=new   ListNode (val);
                break;
            }
        }

    }
    public static void DeleteAtEnd() {
         ListNode pre=null, curr = head;
        while (curr.next != null) {
            pre = curr;
            curr = curr.next;
        }
        pre.next=null;
    }

    public static void displayInRange(double value1,double value2){
         ListNode curr=head;
        while(curr!=null){
            if(curr.data>value1 && curr.data<value2)
                System.out.println(curr.data);
            curr= curr.next;
        }
    }
    public String toString (){
        return data+""+next;
    }


}




