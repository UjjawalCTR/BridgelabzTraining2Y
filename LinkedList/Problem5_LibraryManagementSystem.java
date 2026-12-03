class BookNode {
    String title;
    String author;
    String genre;
    int bookId;
    boolean isAvailable;
    BookNode prev;
    BookNode next;

    public BookNode(String title, String author, String genre, int bookId, boolean isAvailable) {
        this.title = title;
        this.author = author;
        this.genre = genre;
        this.bookId = bookId;
        this.isAvailable = isAvailable;
    }
}

class LibraryDoublyLinkedList {
    private BookNode head;
    private BookNode tail;
    private int count = 0;

    public void addAtBeginning(String title, String author, String genre, int bookId, boolean isAvailable) {
        BookNode newNode = new BookNode(title, author, genre, bookId, isAvailable);
        if (head == null) {
            head = tail = newNode;
        } else {
            newNode.next = head;
            head.prev = newNode;
            head = newNode;
        }
        count++;
    }

    public void addAtEnd(String title, String author, String genre, int bookId, boolean isAvailable) {
        BookNode newNode = new BookNode(title, author, genre, bookId, isAvailable);
        if (tail == null) {
            head = tail = newNode;
        } else {
            tail.next = newNode;
            newNode.prev = tail;
            tail = newNode;
        }
        count++;
    }

    public void addAtPosition(int position, String title, String author, String genre, int bookId, boolean isAvailable) {
        if (position <= 1 || head == null) {
            addAtBeginning(title, author, genre, bookId, isAvailable);
            return;
        }
        BookNode current = head;
        for (int i = 1; i < position - 1 && current.next != null; i++) {
            current = current.next;
        }
        if (current == tail) {
            addAtEnd(title, author, genre, bookId, isAvailable);
            return;
        }
        BookNode newNode = new BookNode(title, author, genre, bookId, isAvailable);
        newNode.next = current.next;
        newNode.prev = current;
        current.next.prev = newNode;
        current.next = newNode;
        count++;
    }

    public boolean removeByBookId(int bookId) {
        if (head == null) return false;
        BookNode current = head;
        while (current != null && current.bookId != bookId) {
            current = current.next;
        }
        if (current == null) return false;
        if (current == head && current == tail) {
            head = tail = null;
        } else if (current == head) {
            head = head.next;
            head.prev = null;
        } else if (current == tail) {
            tail = tail.prev;
            tail.next = null;
        } else {
            current.prev.next = current.next;
            current.next.prev = current.prev;
        }
        current.next = null;
        current.prev = null;
        count--;
        return true;
    }

    public void searchByTitleOrAuthor(String query) {
        BookNode current = head;
        boolean found = false;
        while (current != null) {
            if (current.title.equalsIgnoreCase(query) || current.author.equalsIgnoreCase(query)) {
                System.out.println("ID: " + current.bookId + " | " + current.title + " by " + current.author + " | Available: " + current.isAvailable);
                found = true;
            }
            current = current.next;
        }
        if (!found) System.out.println("No matching book found for: " + query);
    }

    public boolean updateAvailability(int bookId, boolean status) {
        BookNode current = head;
        while (current != null) {
            if (current.bookId == bookId) {
                current.isAvailable = status;
                return true;
            }
            current = current.next;
        }
        return false;
    }

    public void displayForward() {
        if (head == null) {
            System.out.println("Library is empty.");
            return;
        }
        BookNode current = head;
        while (current != null) {
            System.out.println("ID: " + current.bookId + " | " + current.title + " | " + current.author + " | " + current.genre + " | Available: " + current.isAvailable);
            current = current.next;
        }
    }

    public void displayReverse() {
        if (tail == null) {
            System.out.println("Library is empty.");
            return;
        }
        BookNode current = tail;
        while (current != null) {
            System.out.println("ID: " + current.bookId + " | " + current.title + " | " + current.author + " | " + current.genre + " | Available: " + current.isAvailable);
            current = current.prev;
        }
    }

    public int getTotalBooks() {
        return count;
    }
}

public class Problem5_LibraryManagementSystem {
    public static void main(String[] args) {
        LibraryDoublyLinkedList library = new LibraryDoublyLinkedList();
        library.addAtEnd("1984", "George Orwell", "Dystopian", 301, true);
        library.addAtBeginning("Clean Code", "Robert C. Martin", "Programming", 302, true);
        library.addAtPosition(2, "Dune", "Frank Herbert", "Sci-Fi", 303, false);
        library.displayForward();
        System.out.println("Total Books: " + library.getTotalBooks());
        library.updateAvailability(303, true);
        library.searchByTitleOrAuthor("Dune");
        library.removeByBookId(301);
        System.out.println("Reverse Display after Removal:");
        library.displayReverse();
    }
}
