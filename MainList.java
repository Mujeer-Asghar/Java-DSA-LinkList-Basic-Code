//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

import java.util.Scanner;

public class MainList {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ListNode first = new ListNode((double)2.0F);
        ListNode.head = first;
        ListNode sec = new ListNode((double)3.0F);
        first.next = sec;
        ListNode third = new ListNode(3.4);
        sec.next = third;

        int subch;
        do {
            System.out.println(" press 1 to insert");
            System.out.println(" press 2 to for display");
            System.out.println("press 3 for deleteAtFront");
            System.out.println("press 4 for search in range");
            System.out.println(" press 5 for exit");
            subch = sc.nextInt();
            if (subch == 1) {
                System.out.println("enter your  value to insert on first");
                double val = sc.nextDouble();
                if (val > (double)3.5F) {
                    ListNode.InsertAtFront(val);
                } else {
                    ListNode.InsertAtEnd(val);
                }
            } else if (subch == 2) {
                System.out.println("All values on display");
                ListNode.display();
            } else if (subch == 3) {
                ListNode.DeleteAtFront();
            } else if (subch == 4) {
                System.out.println("enter your  first value");
                double val1 = sc.nextDouble();
                System.out.println("enter your  second value t");
                double val2 = sc.nextDouble();
                ListNode.displayInRange(val1, val2);
            }
        } while(subch != 5);

    }
}
