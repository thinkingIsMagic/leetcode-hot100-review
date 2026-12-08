package graph.p0208;

import java.util.List;

/** 208. 实现 Trie (前缀树) */
public class Trie {
    private final Node root = new Node();

    public Trie() {
    }

    public void insert(String word) {
        Node node = root;
        for (int i = 0; i < word.length(); i++) {
            int letter = word.charAt(i) - 'a';
            if (node.children[letter] == null) {
                node.children[letter] = new Node();
            }
            node = node.children[letter];
        }
        node.word = true;
    }

    public boolean search(String word) {
        Node node = find(word);
        return node != null && node.word;
    }

    public boolean startsWith(String prefix) {
        return find(prefix) != null;
    }

    private Node find(String text) {
        Node node = root;
        for (int i = 0; i < text.length() && node != null; i++) {
            node = node.children[text.charAt(i) - 'a'];
        }
        return node;
    }

    private static class Node {
        final Node[] children = new Node[26];
        boolean word;
    }

    // 本地示例与构造方法。
    public static void main(String[] args) {
        Trie trie = new Trie();
        trie.insert("apple");
        boolean word = trie.search("apple");
        boolean shorterWord = trie.search("app");
        boolean prefix = trie.startsWith("app");
        trie.insert("app");
        System.out.println(List.of(word, shorterWord, prefix, trie.search("app")));
    }
}
