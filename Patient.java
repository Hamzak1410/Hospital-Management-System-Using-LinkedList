public class Patient {
    Node head;

    public void AddFirst(String data) {
        Node newNode = new Node(data);
        if (head == null) {
            head = newNode;
        } else {
            newNode.next = head;
            head.prev = newNode;
            head = newNode;
        }
    }
    public void AddLast(String data) {
        Node newNode = new Node(data);
        if (head == null) {
            head = newNode;
        } else {
            Node current = head;
            while (current.next != null) {
                current = current.next;
            }
            current.next = newNode;
            newNode.prev = current;
        }
    }
    public void display() {
        Node current = head;
        if (current == null) {
            System.out.println("No Patient");
            return;
        }
        while (current != null) {
            System.out.println(current.data);
            current = current.next;
        }
    }

    public void removePatient(String id) {
        if (head == null) {
            System.out.println("The patient list is empty.");
            return;
        }
        Node current = head;
        while (current != null) {
            if (current.data.contains("ID: " + id)) {
                if (current.prev != null) {
                    current.prev.next = current.next;
                } else {
                    head = current.next;
                }
                if (current.next != null) {
                    current.next.prev = current.prev;
                }
                System.out.println("Patient with ID: " + id + " removed successfully.");
                return;
            }

            current = current.next;
        }
        System.out.println("Patient with ID: " + id + " not found.");
    }

    public void CountingSortByAge() {
        if (head == null) {
            System.out.println("No patients to sort.");
            return;
        }
        try {
            Node temp = head;
            int maxAge = 0;
            int count = 0;
            while (temp != null) {
                String[] details = temp.data.split(", Age: ");
                if (details.length < 2) {
                    System.out.println("Irrelevant data: " + temp.data);
                    return;
                }
                int age = Integer.parseInt(details[1].split(",")[0].trim());
                maxAge = Math.max(maxAge, age);
                count++;
                temp = temp.next;
            }
            int[] ageCount = new int[maxAge + 1];
            String[] sortedData = new String[count];
            temp = head;
            while (temp != null) {
                String[] details = temp.data.split(", Age: ");
                int age = Integer.parseInt(details[1].split(",")[0].trim());
                ageCount[age]++;
                temp = temp.next;
            }

            for (int i = 1; i <= maxAge; i++) {
                ageCount[i] += ageCount[i - 1];
            }

            temp = head;
            while (temp != null) {
                String[] details = temp.data.split(", Age: ");
                int age = Integer.parseInt(details[1].split(",")[0].trim());
                sortedData[--ageCount[age]] = temp.data;
                temp = temp.next;
            }
            temp = head;
            int index = 0;
            while (temp != null) {
                temp.data = sortedData[index++];
                temp = temp.next;
            }

            System.out.println("Patients sorted by age: ");
        } catch (NumberFormatException e) {
            System.out.println("Error in age");
        } catch (Exception e) {
            System.out.println("An error occurred: " + e.getMessage());
        }
    }
}

