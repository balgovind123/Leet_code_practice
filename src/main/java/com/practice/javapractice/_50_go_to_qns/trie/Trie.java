package com.practice.javapractice._50_go_to_qns.trie;


import java.util.ArrayList;
import java.util.List;

// Define a class for the trie data structure
class Trie {
    // Define a struct for
// each node in the trie
    static class Node {
        // Array to store
// links to child nodes
        Node[] links;
        // Counter for number of
// words that end at this node
        int cntEndWith;
        // Counter for number of words
// that have this node as a prefix
        int cntPrefix;

        // Constructor for Node
        Node() {
            links = new Node[26];
            cntEndWith = 0;
            cntPrefix = 0;
        }

        // Function to check if the
        // node contains a specific key
        boolean containsKey(char ch) {
            // Check if the link corresponding
            // to the character exists
            return links[ch - 'a'] != null;
        }

        // Function to get the child
        // node corresponding to a key
        Node get(char ch) {
            // Return the link
            // corresponding to the character
            return links[ch - 'a'];
        }

        // Function to insert a child
        // node with a specific key
        void put(char ch, Node node) {
            // Set the link corresponding to
            // the character to the provided node
            links[ch - 'a'] = node;
        }

        // Function to increment the
        // count of words that end at this node
        void increaseEnd() {
            // Increment the counter
            cntEndWith++;
        }

        // Function to increment the count of
        // words that have this node as a prefix
        void increasePrefix() {
            // Increment the counter
            cntPrefix++;
        }

        // Function to decrement the count
        // of words that end at this node
        void deleteEnd() {
            // Decrement the counter
            cntEndWith--;
        }

        // Function to decrement the count of
        // words that have this node as a prefix
        void reducePrefix() {
            // Decrement the counter
            cntPrefix--;
        }
    }

    // Pointer to the
    // root node of the trie
    private Node root;

    // Constructor to initialize
    // the trie with an empty root node
    Trie() {
        // Create a new root node
        root = new Node();
    }

    // Function to insert
    // a word into the trie
    void insert(String word) {
        // Start from the root node
        Node node = root;
        // Iterate over each
        // character in the word
        for (int i = 0; i < word.length(); i++) {
            // If the character is
            // not already in the trie
            if (!node.containsKey(word.charAt(i))) {
                // Create a new node
                // for the character
                node.put(word.charAt(i), new Node());
            }
            // Move to the child node
            // corresponding to the character
            node = node.get(word.charAt(i));
            // Increment the prefix
            // count for the node
            node.increasePrefix();
        }
        // Increment the end count
        // for the last node of the word
        node.increaseEnd();
    }

    // Function to count the number
    // of words equal to a given word
    int countWordsEqualTo(String word) {
        // Start from the root node
        Node node = root;
        // Iterate over each character in the word
        for (int i = 0; i < word.length(); i++) {
            // If the character is found in the trie
            if (node.containsKey(word.charAt(i))) {
                // Move to the child node
                // corresponding to the character
                node = node.get(word.charAt(i));
            } else {
                // Return 0 if the
                // character is not found
                return 0;
            }
        }
        // Return the count of
        // words ending at the node
        return node.cntEndWith;
    }

    // Function to count the number of
    // words starting with a given prefix
    int countWordsStartingWith(String word) {
        // Start from the root node
        Node node = root;
        // Iterate over each character in the prefix
        for (int i = 0; i < word.length(); i++) {
            // If the character is found in the trie
            if (node.containsKey(word.charAt(i))) {
                // Move to the child node
                // corresponding to the character
                node = node.get(word.charAt(i));
            } else {
                // Return 0 if the
                // character is not found
                return 0;
            }
        }
        // Return the count of
        // words with the prefix
        return node.cntPrefix;
    }

    // Function to erase a
    // word from the trie
    void erase(String word) {
        // Start from the root node
        Node node = root;
        // Iterate over each
        // character in the word
        for (int i = 0; i < word.length(); i++) {
            // If the character is
            // found in the trie
            if (node.containsKey(word.charAt(i))) {
                // Move to the child node
                // corresponding to the character
                node = node.get(word.charAt(i));
                // Decrement the prefix
                // count for the node
                node.reducePrefix();
            } else {
                // Return if the
                // character is not found
                return;
            }
        }
        // Decrement the end count
        // for the last node of the word
        node.deleteEnd();
    }

    // Public method to get all words with a given prefix
    List<String> getWordsWithPrefix(String prefix) {
        List<String> result = new ArrayList<>();
        Node node = root;

        // Step 1: Traverse the trie up to the end of the prefix
        for (char ch : prefix.toCharArray()) {
            if (!node.containsKey(ch)) {
                return result; // Prefix not found
            }
            node = node.get(ch);
        }

        // Step 2: From this node, collect all words
        collectWords(node, new StringBuilder(prefix), result);
        return result;
    }

    // Helper recursive method to collect all words from a given node
    private void collectWords(Node node, StringBuilder prefix, List<String> result) {
        if (node.cntEndWith > 0) {
            result.add(prefix.toString());
        }

        for (char ch = 'a'; ch <= 'z'; ch++) {
            if (node.containsKey(ch)) {
                prefix.append(ch);
                collectWords(node.get(ch), prefix, result);
                prefix.deleteCharAt(prefix.length() - 1); // backtrack
            }
        }
    }

    // Function to search for a word in the trie
    boolean search(String word) {
        Node node = root;
        for (int i = 0; i < word.length(); i++) {
            char ch = word.charAt(i);
            if (!node.containsKey(ch)) {
                return false;
            }
            node = node.get(ch);
        }
        return node.cntEndWith > 0;
    }

    // Public method to search using wildcards ('.' means any character)
    List<String> searchWithWildcard(String pattern) {
        List<String> result = new ArrayList<>();
        searchHelper(pattern, 0, root, new StringBuilder(), result);
        return result;
    }
    /*
    wildcard search
     */
    // Recursive helper
    private void searchHelper(String pattern, int index, Node node, StringBuilder path, List<String> result) {
        if (node == null) return;

        if (index == pattern.length()) {
            if (node.cntEndWith > 0) {
                result.add(path.toString());
            }
            return;
        }

        char ch = pattern.charAt(index);

        if (ch == '.') {
            for (char c = 'a'; c <= 'z'; c++) {
                if (node.containsKey(c)) {
                    path.append(c);
                    searchHelper(pattern, index + 1, node.get(c), path, result);
                    path.deleteCharAt(path.length() - 1); // backtrack
                }
            }
        } else {
            if (!node.containsKey(ch)) return;
            path.append(ch);
            searchHelper(pattern, index + 1, node.get(ch), path, result);
            path.deleteCharAt(path.length() - 1); // backtrack
        }
    }

    public static void main(String[] args) {
        Trie trie = new Trie();
        trie.insert("apple");
        trie.insert("app");
        System.out.println("Inserting strings 'apple', 'app' into Trie");
        System.out.print("Count Words Equal to 'apple': ");
        System.out.println(trie.countWordsEqualTo("apple"));
        System.out.print("Count Words Starting With 'app': ");
        System.out.println(trie.countWordsStartingWith("app"));
        System.out.println("Erasing word 'app' from trie");
        trie.erase("app");
        System.out.print("Count Words Equal to 'apple': ");
        System.out.println(trie.countWordsEqualTo("apple"));
        System.out.print("Count Words Starting With 'apple': ");
        System.out.println(trie.countWordsStartingWith("app"));
    }
}





