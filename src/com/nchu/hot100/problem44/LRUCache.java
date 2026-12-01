package com.nchu.hot100.problem44;

import com.nchu.hot100.problem4.ListNode;

import java.util.HashMap;

class LRUCache {
    class LinkedNode {
        int key;
        int val;
        LinkedNode next;
        LinkedNode pre;
        public LinkedNode() {}
        public LinkedNode(int key,int val,LinkedNode next,LinkedNode pre) {this.key = key;this.val = val;this.next = next;this.pre = pre;}
    }
    private int capacity;
    private int size;
    private LinkedNode dummyHead;
    private LinkedNode dummyTail;
    private HashMap<Integer,LinkedNode> map;
    public LRUCache(int capacity) {
        this.capacity = capacity;
        this.size = 0;
        dummyHead = new LinkedNode();
        dummyTail = new LinkedNode();
        dummyHead.next = dummyTail;
        dummyTail.pre = dummyHead;
        map = new HashMap<>();
    }

    public int get(int key) {
        LinkedNode node =  map.get(key);
        if(node == null) {
            return -1;
        }
        moveToHead(node);
        return node.val;
    }

    public void put(int key, int value) {
        LinkedNode node = map.get(key);
        if(node != null) {
            moveToHead(node);
            node.val = value;
            return;
        }
        if(size >= capacity) {
            map.remove(dummyTail.pre.key);
            remove(dummyTail.pre);
        } else {
            size++;
        }
        node = new LinkedNode();
        node.val = value;
        node.key = key;
        addToHead(node);
        map.put(key,node);
    }

    private void moveToHead(LinkedNode node) {
        remove(node);
        addToHead(node);
    }

    private void remove(LinkedNode node) {
        LinkedNode temp = node.pre;
        temp.next = node.next;
        node.next.pre = temp;
    }

    private void addToHead(LinkedNode node) {
        LinkedNode temp = dummyHead.next;
        dummyHead.next = node;
        node.pre = dummyHead;
        node.next = temp;
        temp.pre = node;
    }
}

/**
 * Your LRUCache object will be instantiated and called as such:
 * LRUCache obj = new LRUCache(capacity);
 * int param_1 = obj.get(key);
 * obj.put(key,value);
 */
