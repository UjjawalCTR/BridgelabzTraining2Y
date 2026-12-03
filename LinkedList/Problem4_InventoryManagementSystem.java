class ItemNode {
    String itemName;
    int itemId;
    int quantity;
    double price;
    ItemNode next;

    public ItemNode(String itemName, int itemId, int quantity, double price) {
        this.itemName = itemName;
        this.itemId = itemId;
        this.quantity = quantity;
        this.price = price;
    }
}

class InventoryLinkedList {
    private ItemNode head;
    private ItemNode tail;

    public void addAtBeginning(String itemName, int itemId, int quantity, double price) {
        ItemNode newNode = new ItemNode(itemName, itemId, quantity, price);
        if (head == null) {
            head = tail = newNode;
        } else {
            newNode.next = head;
            head = newNode;
        }
    }

    public void addAtEnd(String itemName, int itemId, int quantity, double price) {
        ItemNode newNode = new ItemNode(itemName, itemId, quantity, price);
        if (head == null) {
            head = tail = newNode;
        } else {
            tail.next = newNode;
            tail = newNode;
        }
    }

    public void addAtPosition(int position, String itemName, int itemId, int quantity, double price) {
        if (position <= 1 || head == null) {
            addAtBeginning(itemName, itemId, quantity, price);
            return;
        }
        ItemNode current = head;
        for (int i = 1; i < position - 1 && current.next != null; i++) {
            current = current.next;
        }
        if (current.next == null) {
            addAtEnd(itemName, itemId, quantity, price);
            return;
        }
        ItemNode newNode = new ItemNode(itemName, itemId, quantity, price);
        newNode.next = current.next;
        current.next = newNode;
    }

    public boolean removeById(int itemId) {
        if (head == null) return false;
        if (head.itemId == itemId) {
            ItemNode temp = head;
            head = head.next;
            if (head == null) tail = null;
            temp.next = null;
            return true;
        }
        ItemNode current = head;
        while (current.next != null && current.next.itemId != itemId) {
            current = current.next;
        }
        if (current.next == null) return false;
        ItemNode toDelete = current.next;
        if (toDelete == tail) tail = current;
        current.next = toDelete.next;
        toDelete.next = null;
        return true;
    }

    public boolean updateQuantity(int itemId, int newQuantity) {
        ItemNode item = searchById(itemId);
        if (item != null) {
            item.quantity = newQuantity;
            return true;
        }
        return false;
    }

    public ItemNode searchById(int itemId) {
        ItemNode current = head;
        while (current != null) {
            if (current.itemId == itemId) return current;
            current = current.next;
        }
        return null;
    }

    public ItemNode searchByName(String itemName) {
        ItemNode current = head;
        while (current != null) {
            if (current.itemName.equalsIgnoreCase(itemName)) return current;
            current = current.next;
        }
        return null;
    }

    public double calculateTotalValue() {
        double total = 0;
        ItemNode current = head;
        while (current != null) {
            total += current.price * current.quantity;
            current = current.next;
        }
        return total;
    }

    public void sortInventory(String criteria, boolean ascending) {
        head = mergeSort(head, criteria, ascending);
        tail = head;
        if (tail != null) {
            while (tail.next != null) {
                tail = tail.next;
            }
        }
    }

    private ItemNode mergeSort(ItemNode node, String criteria, boolean ascending) {
        if (node == null || node.next == null) return node;
        ItemNode middle = getMiddle(node);
        ItemNode nextOfMiddle = middle.next;
        middle.next = null;
        ItemNode left = mergeSort(node, criteria, ascending);
        ItemNode right = mergeSort(nextOfMiddle, criteria, ascending);
        return sortedMerge(left, right, criteria, ascending);
    }

    private ItemNode sortedMerge(ItemNode a, ItemNode b, String criteria, boolean ascending) {
        if (a == null) return b;
        if (b == null) return a;
        int comparison;
        if (criteria.equalsIgnoreCase("name")) {
            comparison = a.itemName.compareToIgnoreCase(b.itemName);
        } else {
            comparison = Double.compare(a.price, b.price);
        }
        boolean condition = ascending ? (comparison <= 0) : (comparison >= 0);
        ItemNode result;
        if (condition) {
            result = a;
            result.next = sortedMerge(a.next, b, criteria, ascending);
        } else {
            result = b;
            result.next = sortedMerge(a, b.next, criteria, ascending);
        }
        return result;
    }

    private ItemNode getMiddle(ItemNode node) {
        if (node == null) return node;
        ItemNode slow = node, fast = node;
        while (fast.next != null && fast.next.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow;
    }

    public void displayAll() {
        if (head == null) {
            System.out.println("Inventory is empty.");
            return;
        }
        ItemNode current = head;
        while (current != null) {
            System.out.println("ID: " + current.itemId + " | Name: " + current.itemName + " | Qty: " + current.quantity + " | Price: " + current.price);
            current = current.next;
        }
    }
}

public class Problem4_InventoryManagementSystem {
    public static void main(String[] args) {
        InventoryLinkedList inventory = new InventoryLinkedList();
        inventory.addAtEnd("Laptop", 201, 5, 850.0);
        inventory.addAtBeginning("Mouse", 202, 20, 25.0);
        inventory.addAtPosition(2, "Keyboard", 203, 15, 45.0);
        inventory.displayAll();
        System.out.println("Total Inventory Value: " + inventory.calculateTotalValue());
        inventory.sortInventory("price", true);
        System.out.println("Sorted by Price (Asc):");
        inventory.displayAll();
    }
}
