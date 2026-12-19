/*
// Definition for a Node.
class Node {
    int val;
    Node next;
    Node random;

    public Node(int val) {
        this.val = val;
        this.next = null;
        this.random = null;
    }
}
*/

class Solution {
    public Node copyRandomList(Node head) {
        Node temp=head;
        HashMap<Node,Node> map=new HashMap<>();
        while(temp!=null)
        {
            Node n=new Node(temp.val);
            map.put(temp,n);
            temp=temp.next;
        }
        Node temp1=head;
        while(temp1!=null)
        {
            Node n=map.get(temp1);
            n.random=map.get(temp1.random);
            n.next=map.get(temp1.next);
            temp1=temp1.next;
        }   
        return map.get(head);
           

        
        
    }
}