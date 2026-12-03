class StudentNode {
    int rollNumber;
    String name;
    int age;
    String grade;
    StudentNode next;

    public StudentNode(int rollNumber, String name, int age, String grade) {
        this.rollNumber = rollNumber;
        this.name = name;
        this.age = age;
        this.grade = grade;
        this.next = null;
    }
}

class StudentLinkedList {
    private StudentNode head;
    private StudentNode tail;

    public void addAtBeginning(int rollNumber, String name, int age, String grade) {
        StudentNode newNode = new StudentNode(rollNumber, name, age, grade);
        if (head == null) {
            head = tail = newNode;
        } else {
            newNode.next = head;
            head = newNode;
        }
    }

    public void addAtEnd(int rollNumber, String name, int age, String grade) {
        StudentNode newNode = new StudentNode(rollNumber, name, age, grade);
        if (head == null) {
            head = tail = newNode;
        } else {
            tail.next = newNode;
            tail = newNode;
        }
    }

    public void addAtPosition(int position, int rollNumber, String name, int age, String grade) {
        if (position <= 1 || head == null) {
            addAtBeginning(rollNumber, name, age, grade);
            return;
        }
        StudentNode current = head;
        for (int i = 1; i < position - 1 && current.next != null; i++) {
            current = current.next;
        }
        if (current.next == null) {
            addAtEnd(rollNumber, name, age, grade);
            return;
        }
        StudentNode newNode = new StudentNode(rollNumber, name, age, grade);
        newNode.next = current.next;
        current.next = newNode;
    }

    public boolean deleteByRollNumber(int rollNumber) {
        if (head == null) return false;
        if (head.rollNumber == rollNumber) {
            StudentNode temp = head;
            head = head.next;
            if (head == null) tail = null;
            temp.next = null;
            return true;
        }
        StudentNode current = head;
        while (current.next != null && current.next.rollNumber != rollNumber) {
            current = current.next;
        }
        if (current.next == null) return false;
        StudentNode toDelete = current.next;
        if (toDelete == tail) tail = current;
        current.next = toDelete.next;
        toDelete.next = null;
        return true;
    }

    public StudentNode searchByRollNumber(int rollNumber) {
        StudentNode current = head;
        while (current != null) {
            if (current.rollNumber == rollNumber) return current;
            current = current.next;
        }
        return null;
    }

    public boolean updateGrade(int rollNumber, String newGrade) {
        StudentNode student = searchByRollNumber(rollNumber);
        if (student != null) {
            student.grade = newGrade;
            return true;
        }
        return false;
    }

    public void displayAll() {
        if (head == null) {
            System.out.println("No student records found.");
            return;
        }
        StudentNode current = head;
        while (current != null) {
            System.out.println("Roll: " + current.rollNumber + ", Name: " + current.name + ", Age: " + current.age + ", Grade: " + current.grade);
            current = current.next;
        }
    }
}

public class Problem1_StudentRecordManagement {
    public static void main(String[] args) {
        StudentLinkedList list = new StudentLinkedList();
        list.addAtEnd(101, "Alice", 20, "A");
        list.addAtBeginning(100, "Bob", 19, "B");
        list.addAtPosition(2, 102, "Charlie", 21, "A+");
        list.displayAll();
        list.updateGrade(100, "A");
        System.out.println("After Grade Update:");
        list.displayAll();
        list.deleteByRollNumber(102);
        System.out.println("After Deletion:");
        list.displayAll();
    }
}
