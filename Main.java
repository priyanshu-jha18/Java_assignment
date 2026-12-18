class BrowserHistory {

    private static class Node {
        String url;
        Node prev;
        Node next;

        Node(String url) {
            this.url = url;
        }
    }

    private Node current;

    public BrowserHistory(String homepage) {
        current = new Node(homepage);
    }

    public void visit(String url) {
        Node node = new Node(url);
        current.next = null; // Clear all forward history
        node.prev = current;
        current.next = node;
        current = node;
    }

    public String back(int steps) {
        while (steps > 0 && current.prev != null) {
            current = current.prev;
            steps--;
        }
        return current.url;
    }

    public String forward(int steps) {
        while (steps > 0 && current.next != null) {
            current = current.next;
            steps--;
        }
        return current.url;
    }
}

public class Main {
    public static void main(String[] args) {
        BrowserHistory browserHistory = new BrowserHistory("leetcode.com");
        browserHistory.visit("google.com");
        browserHistory.visit("facebook.com");
        browserHistory.visit("youtube.com");

        System.out.println(browserHistory.back(1));    // facebook.com
        System.out.println(browserHistory.back(1));    // google.com
        System.out.println(browserHistory.forward(1)); // facebook.com

        browserHistory.visit("linkedin.com");

        System.out.println(browserHistory.forward(2)); // linkedin.com
        System.out.println(browserHistory.back(2));    // google.com
        System.out.println(browserHistory.back(7));    // leetcode.com
    }
}