class ProcessNode {
    int processId;
    int burstTime;
    int remainingTime;
    int priority;
    int waitingTime;
    int turnAroundTime;
    ProcessNode next;

    public ProcessNode(int processId, int burstTime, int priority) {
        this.processId = processId;
        this.burstTime = burstTime;
        this.remainingTime = burstTime;
        this.priority = priority;
    }
}

class RoundRobinScheduler {
    private ProcessNode head;
    private ProcessNode tail;

    public void addProcess(int processId, int burstTime, int priority) {
        ProcessNode newNode = new ProcessNode(processId, burstTime, priority);
        if (head == null) {
            head = tail = newNode;
            newNode.next = head;
        } else {
            tail.next = newNode;
            tail = newNode;
            tail.next = head;
        }
    }

    public void removeProcess(int processId) {
        if (head == null) return;
        ProcessNode curr = head;
        ProcessNode prev = tail;
        do {
            if (curr.processId == processId) {
                if (head == tail) {
                    head = tail = null;
                } else if (curr == head) {
                    head = head.next;
                    tail.next = head;
                } else if (curr == tail) {
                    tail = prev;
                    tail.next = head;
                } else {
                    prev.next = curr.next;
                }
                curr.next = null;
                return;
            }
            prev = curr;
            curr = curr.next;
        } while (curr != head);
    }

    public void displayQueue() {
        if (head == null) {
            System.out.println("Queue is empty.");
            return;
        }
        ProcessNode temp = head;
        do {
            System.out.print("[P" + temp.processId + " | Rem: " + temp.remainingTime + "] -> ");
            temp = temp.next;
        } while (temp != head);
        System.out.println("(head)");
    }

    public void simulate(int timeQuantum) {
        if (head == null) return;
        int currentTime = 0;
        int totalProcesses = 0;
        int totalWaitingTime = 0;
        int totalTurnAroundTime = 0;

        ProcessNode temp = head;
        do {
            totalProcesses++;
            temp = temp.next;
        } while (temp != head);

        ProcessNode current = head;
        int round = 1;

        while (head != null) {
            System.out.println("--- Round " + round + " ---");
            int activeInRound = 0;
            ProcessNode counter = head;
            do {
                activeInRound++;
                counter = counter.next;
            } while (counter != head);

            for (int i = 0; i < activeInRound && head != null; i++) {
                ProcessNode nextNode = current.next;
                int execTime = Math.min(current.remainingTime, timeQuantum);
                current.remainingTime -= execTime;
                currentTime += execTime;

                if (current.remainingTime == 0) {
                    current.turnAroundTime = currentTime;
                    current.waitingTime = current.turnAroundTime - current.burstTime;
                    totalTurnAroundTime += current.turnAroundTime;
                    totalWaitingTime += current.waitingTime;
                    int finishedId = current.processId;
                    removeProcess(finishedId);
                    current = (head == null) ? null : nextNode;
                } else {
                    current = nextNode;
                }
            }
            displayQueue();
            round++;
        }

        System.out.println("Average Waiting Time: " + (double) totalWaitingTime / totalProcesses);
        System.out.println("Average Turn-Around Time: " + (double) totalTurnAroundTime / totalProcesses);
    }
}

public class Problem6_RoundRobinScheduling {
    public static void main(String[] args) {
        RoundRobinScheduler rr = new RoundRobinScheduler();
        rr.addProcess(1, 10, 2);
        rr.addProcess(2, 4, 1);
        rr.addProcess(3, 6, 3);
        rr.simulate(3);
    }
}
