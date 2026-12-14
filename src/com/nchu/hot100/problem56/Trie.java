package com.nchu.hot100.problem56;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

/*class Trie {
    HashSet<String> set;
    List<List<Character>> lists;
    public Trie() {
        set = new HashSet<>();
        lists = new ArrayList<>();
    }

    public void insert(String word) {
        if(!set.contains(word)) {
            set.add(word);
            char[] charArray = word.toCharArray();
            ArrayList<Character> list = new ArrayList<>();
            for (char c : charArray) {
                list.add(c);
            }
            if(!list.isEmpty()) {
                lists.add(list);
            }
        }
    }

    public boolean search(String word) {
        return set.contains(word);
    }

    public boolean startsWith(String prefix) {
        char[] charArray = prefix.toCharArray();
        for (List<Character> list : lists) {
            if (list.get(0) == charArray[0] && list.size() >= charArray.length) {
                for (int j = 0; j < charArray.length; j++) {
                    if (charArray[j] != list.get(j)) {
                        break;
                    }
                    if (j == charArray.length - 1) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}*/
class Trie {
    class TrieNode {
        TrieNode[] children = new TrieNode[26];
        boolean isEnd;
    }
    TrieNode root;
    public Trie() {
        root = new TrieNode();
    }

    public void insert(String word) {
        TrieNode node = root;
        for(int i = 0;i < word.length();i++) {
            char c = word.charAt(i);
            int index = c - 'a';
            if(node.children[index] == null) {
                node.children[index] = new TrieNode();
            }
            node = node.children[index];
        }
        node.isEnd = true;
    }

    public boolean search(String word) {
        TrieNode node = root;
        for(int i = 0;i < word.length();i++) {
            char c = word.charAt(i);
            int index = c - 'a';
            if(node.children[index] == null) {
                return false;
            }
            node = node.children[index];
        }
        return node.isEnd;
    }

    public boolean startsWith(String prefix) {
        TrieNode node = root;
        for(int i = 0;i < prefix.length();i++) {
            char c = prefix.charAt(i);
            int index = c - 'a';
            if(node.children[index] == null) {
                return false;
            }
            node = node.children[index];
        }
        return true;
    }
}

/**
 * Your Trie object will be instantiated and called as such:
 * Trie obj = new Trie();
 * obj.insert(word);
 * boolean param_2 = obj.search(word);
 * boolean param_3 = obj.startsWith(prefix);
 */
