class TaskNode {
    int taskId;
    String taskName;
    int priority;
    String dueDate;
    TaskNode next;

    public TaskNode(int taskId, String taskName, int priority, String dueDate) {
        this.taskId = taskId;
        this.taskName = taskName;
        this.priority = priority;
        this.dueDate = dueDate;
    }
}

class CircularTaskScheduler {
    private TaskNode head;
    private TaskNode tail;
    private TaskNode currentTask;

    public void addAtBeginning(int taskId, String taskName, int priority, String dueDate) {
        TaskNode newNode = new TaskNode(taskId, taskName, priority, dueDate);
        if (head == null) {
            head = tail = newNode;
            newNode.next = head;
            currentTask = head;
        } else {
            newNode.next = head;
            head = newNode;
            tail.next = head;
        }
    }

    public void addAtEnd(int taskId, String taskName, int priority, String dueDate) {
        TaskNode newNode = new TaskNode(taskId, taskName, priority, dueDate);
        if (head == null) {
            head = tail = newNode;
            newNode.next = head;
            currentTask = head;
        } else {
            tail.next = newNode;
            tail = newNode;
            tail.next = head;
        }
    }

    public void addAtPosition(int position, int taskId, String taskName, int priority, String dueDate) {
        if (position <= 1 || head == null) {
            addAtBeginning(taskId, taskName, priority, dueDate);
            return;
        }
        TaskNode temp = head;
        int count = 1;
        while (count < position - 1 && temp.next != head) {
            temp = temp.next;
            count++;
        }
        if (temp == tail) {
            addAtEnd(taskId, taskName, priority, dueDate);
            return;
        }
        TaskNode newNode = new TaskNode(taskId, taskName, priority, dueDate);
        newNode.next = temp.next;
        temp.next = newNode;
    }

    public boolean removeByTaskId(int taskId) {
        if (head == null) return false;
        TaskNode curr = head;
        TaskNode prev = tail;
        do {
            if (curr.taskId == taskId) {
                if (head == tail) {
                    head = tail = currentTask = null;
                } else {
                    if (curr == head) {
                        head = head.next;
                        tail.next = head;
                    } else if (curr == tail) {
                        tail = prev;
                        tail.next = head;
                    } else {
                        prev.next = curr.next;
                    }
                    if (currentTask == curr) {
                        currentTask = curr.next;
                    }
                }
                curr.next = null;
                return true;
            }
            prev = curr;
            curr = curr.next;
        } while (curr != head);
        return false;
    }

    public void viewAndMoveNext() {
        if (currentTask == null) {
            System.out.println("No tasks scheduled.");
            return;
        }
        System.out.println("Executing Task: " + currentTask.taskId + " - " + currentTask.taskName + " (Priority: " + currentTask.priority + ")");
        currentTask = currentTask.next;
    }

    public void displayAll() {
        if (head == null) {
            System.out.println("Task list is empty.");
            return;
        }
        TaskNode temp = head;
        do {
            System.out.println("ID: " + temp.taskId + ", Name: " + temp.taskName + ", Priority: " + temp.priority + ", Due: " + temp.dueDate);
            temp = temp.next;
        } while (temp != head);
    }

    public void searchByPriority(int priority) {
        if (head == null) {
            System.out.println("Task list is empty.");
            return;
        }
        TaskNode temp = head;
        boolean found = false;
        do {
            if (temp.priority == priority) {
                System.out.println("ID: " + temp.taskId + ", Name: " + temp.taskName + ", Due: " + temp.dueDate);
                found = true;
            }
            temp = temp.next;
        } while (temp != head);
        if (!found) System.out.println("No tasks with priority: " + priority);
    }
}

public class Problem3_TaskScheduler {
    public static void main(String[] args) {
        CircularTaskScheduler scheduler = new CircularTaskScheduler();
        scheduler.addAtEnd(1, "Database Backup", 1, "2026-12-05");
        scheduler.addAtBeginning(2, "Security Audit", 2, "2026-12-04");
        scheduler.addAtPosition(2, 3, "Code Review", 1, "2026-12-06");
        scheduler.displayAll();
        scheduler.viewAndMoveNext();
        scheduler.viewAndMoveNext();
        scheduler.searchByPriority(1);
        scheduler.removeByTaskId(2);
        System.out.println("After Deletion:");
        scheduler.displayAll();
    }
}
