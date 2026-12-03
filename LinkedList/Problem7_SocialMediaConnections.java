class FriendNode {
    int friendId;
    FriendNode next;

    public FriendNode(int friendId) {
        this.friendId = friendId;
    }
}

class UserNode {
    int userId;
    String name;
    int age;
    FriendNode friendsHead;
    UserNode next;

    public UserNode(int userId, String name, int age) {
        this.userId = userId;
        this.name = name;
        this.age = age;
    }

    public boolean hasFriend(int friendId) {
        FriendNode curr = friendsHead;
        while (curr != null) {
            if (curr.friendId == friendId) return true;
            curr = curr.next;
        }
        return false;
    }

    public void addFriendId(int friendId) {
        if (hasFriend(friendId)) return;
        FriendNode newNode = new FriendNode(friendId);
        newNode.next = friendsHead;
        friendsHead = newNode;
    }

    public void removeFriendId(int friendId) {
        if (friendsHead == null) return;
        if (friendsHead.friendId == friendId) {
            FriendNode temp = friendsHead;
            friendsHead = friendsHead.next;
            temp.next = null;
            return;
        }
        FriendNode curr = friendsHead;
        while (curr.next != null && curr.next.friendId != friendId) {
            curr = curr.next;
        }
        if (curr.next != null) {
            FriendNode toDelete = curr.next;
            curr.next = toDelete.next;
            toDelete.next = null;
        }
    }

    public int countFriends() {
        int count = 0;
        FriendNode curr = friendsHead;
        while (curr != null) {
            count++;
            curr = curr.next;
        }
        return count;
    }
}

class SocialNetwork {
    private UserNode head;

    public void addUser(int userId, String name, int age) {
        UserNode newUser = new UserNode(userId, name, age);
        newUser.next = head;
        head = newUser;
    }

    public UserNode searchById(int userId) {
        UserNode curr = head;
        while (curr != null) {
            if (curr.userId == userId) return curr;
            curr = curr.next;
        }
        return null;
    }

    public UserNode searchByName(String name) {
        UserNode curr = head;
        while (curr != null) {
            if (curr.name.equalsIgnoreCase(name)) return curr;
            curr = curr.next;
        }
        return null;
    }

    public void addFriendConnection(int userId1, int userId2) {
        if (userId1 == userId2) return;
        UserNode u1 = searchById(userId1);
        UserNode u2 = searchById(userId2);
        if (u1 != null && u2 != null) {
            u1.addFriendId(userId2);
            u2.addFriendId(userId1);
        }
    }

    public void removeFriendConnection(int userId1, int userId2) {
        UserNode u1 = searchById(userId1);
        UserNode u2 = searchById(userId2);
        if (u1 != null && u2 != null) {
            u1.removeFriendId(userId2);
            u2.removeFriendId(userId1);
        }
    }

    public void displayFriends(int userId) {
        UserNode user = searchById(userId);
        if (user == null) {
            System.out.println("User not found.");
            return;
        }
        System.out.print("Friends of " + user.name + ": ");
        FriendNode curr = user.friendsHead;
        while (curr != null) {
            UserNode friend = searchById(curr.friendId);
            if (friend != null) {
                System.out.print(friend.name + " (ID:" + friend.userId + ") ");
            }
            curr = curr.next;
        }
        System.out.println();
    }

    public void findMutualFriends(int userId1, int userId2) {
        UserNode u1 = searchById(userId1);
        UserNode u2 = searchById(userId2);
        if (u1 == null || u2 == null) return;
        System.out.print("Mutual friends between " + u1.name + " and " + u2.name + ": ");
        FriendNode curr = u1.friendsHead;
        boolean found = false;
        while (curr != null) {
            if (u2.hasFriend(curr.friendId)) {
                UserNode mutual = searchById(curr.friendId);
                if (mutual != null) {
                    System.out.print(mutual.name + " ");
                    found = true;
                }
            }
            curr = curr.next;
        }
        if (!found) System.out.print("None");
        System.out.println();
    }

    public void countFriendsForAll() {
        UserNode curr = head;
        while (curr != null) {
            System.out.println(curr.name + " has " + curr.countFriends() + " friends.");
            curr = curr.next;
        }
    }
}

public class Problem7_SocialMediaConnections {
    public static void main(String[] args) {
        SocialNetwork sn = new SocialNetwork();
        sn.addUser(1, "Alice", 22);
        sn.addUser(2, "Bob", 24);
        sn.addUser(3, "Charlie", 23);
        sn.addUser(4, "Diana", 21);

        sn.addFriendConnection(1, 2);
        sn.addFriendConnection(1, 3);
        sn.addFriendConnection(2, 3);
        sn.addFriendConnection(2, 4);

        sn.displayFriends(1);
        sn.findMutualFriends(1, 2);
        sn.countFriendsForAll();
        sn.removeFriendConnection(1, 2);
        System.out.println("After removing connection (1, 2):");
        sn.displayFriends(1);
    }
}
