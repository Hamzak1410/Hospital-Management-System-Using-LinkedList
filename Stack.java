public class Stack {
    private Node top;
    Stack(){
        top=null;
    }

    public void push(String data)
    {
        Node newNode=new Node(data);
        if(top!=null)
        {
            newNode.next=top;
        }
        top=newNode;
    }
    public String pop()
    {
        if(top==null){
            return null;
        }
        String data=top.data;
        top=top.next;
        return data;
    }
}
