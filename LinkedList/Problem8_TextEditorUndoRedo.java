class TextStateNode {
    String content;
    TextStateNode prev;
    TextStateNode next;

    public TextStateNode(String content) {
        this.content = content;
    }
}

class TextEditorHistory {
    private TextStateNode head;
    private TextStateNode tail;
    private TextStateNode current;
    private int size = 0;
    private final int MAX_HISTORY = 10;

    public void addState(String content) {
        TextStateNode newNode = new TextStateNode(content);
        if (head == null) {
            head = tail = current = newNode;
            size = 1;
            return;
        }

        if (current != tail) {
            TextStateNode temp = current.next;
            while (temp != null) {
                TextStateNode nextNode = temp.next;
                temp.prev = null;
                temp.next = null;
                size--;
                temp = nextNode;
            }
            current.next = null;
            tail = current;
        }

        tail.next = newNode;
        newNode.prev = tail;
        tail = newNode;
        current = newNode;
        size++;

        if (size > MAX_HISTORY) {
            TextStateNode oldHead = head;
            head = head.next;
            head.prev = null;
            oldHead.next = null;
            size--;
        }
    }

    public boolean undo() {
        if (current != null && current.prev != null) {
            current = current.prev;
            return true;
        }
        return false;
    }

    public boolean redo() {
        if (current != null && current.next != null) {
            current = current.next;
            return true;
        }
        return false;
    }

    public void displayCurrentState() {
        if (current == null) {
            System.out.println("Editor is empty.");
        } else {
            System.out.println("Current Text: "" + current.content + """);
        }
    }
}

public class Problem8_TextEditorUndoRedo {
    public static void main(String[] args) {
        TextEditorHistory editor = new TextEditorHistory();
        editor.addState("Hello");
        editor.addState("Hello World");
        editor.addState("Hello World!");
        editor.displayCurrentState();

        editor.undo();
        editor.displayCurrentState();

        editor.redo();
        editor.displayCurrentState();

        editor.undo();
        editor.addState("Hello Java");
        editor.displayCurrentState();
    }
}
