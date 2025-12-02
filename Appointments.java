import java.util.NoSuchElementException;
class Appointments
{
    private Node front;
    private Node rear;

    public void enqueue(String data)
    {
        Node newNode = new Node(data);
        if (rear == null) {
            front = rear = newNode;
        } else {
            rear.next = newNode;
            rear = newNode;
        }
    }
    public String dequeue()
    {
        if (front == null) {
            throw new NoSuchElementException("Queue is empty");
        }
        String data = front.data;
        front = front.next;
        if (front == null) {
            rear = null;
        }
        return data;
    }
    public boolean isEmpty()
    {

        return front == null;
    }


}