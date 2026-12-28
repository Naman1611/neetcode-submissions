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
        if(head == null) return head;

        Node curr = head;
        Node prev = null;
        Node newHead = null;
        Map<Node, Node> map = new HashMap<>();
        while(curr != null){
            Node temp = new Node(curr.val);
            map.put(curr,temp);
            if(newHead == null){
                newHead = temp;
                prev = newHead;
            }
            else{
                prev.next = temp;
                prev = temp;
            }

            curr = curr.next;
        }

        curr = head;
        prev = newHead;
        while(curr != null){
            if(curr.random != null)
                prev.random = map.get(curr.random);
            else prev.random = null;
            curr = curr.next;
            prev = prev.next;
        }
        return newHead;
    }
}
