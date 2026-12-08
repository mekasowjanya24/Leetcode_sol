/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public ListNode reverseKGroup(ListNode head, int k) {
        ListNode temp=head;
        
        ListNode dummy=new ListNode(-1);
        ListNode temp1=dummy;
        Stack<ListNode>st=new Stack<>();
        while(temp!=null){
            ListNode y=temp;
            for(int i=1;i<=k;i++){
                st.push(temp);
                temp=temp.next;
                if( i<k &&temp==null){
                temp1.next=y;
                return dummy.next;
            }
            }
           
                while(!st.isEmpty()){
                    temp1.next=st.peek();
                    st.pop();
                    temp1=temp1.next;
                
            }
            temp1.next=null;
        }
        return dummy.next;
        
    }
}