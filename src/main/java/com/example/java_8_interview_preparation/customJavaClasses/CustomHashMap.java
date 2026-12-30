package com.example.java_8_interview_preparation.customJavaClasses;

import java.util.Objects;

public class CustomHashMap<K,V>
{
    /// 1. Node: one key-value pair (linked list for collision)
    static class Node<K,V>{
        K key;
        V value;
        Node<K,V> next;
        Node(K key,V value){
            this.key = key;
            this.value = value;
        }
    }

    /// 2. Bucket array, capacity and size
    private Node<K,V>[] buckets;
    private int capacity = 16;
    private int size =0;

    /// 3. Constructor
    @SuppressWarnings("unchecked")
    public CustomHashMap(){
        buckets = (Node<K,V>[]) new Node[capacity];
    }

    ///  4. Calculate bucket index
    private int getIndex(K key){
        int hash = Objects.hashCode(key);
        return (hash & 0x7ffffff % capacity);
    }

    /// 5.Insert or update(handle collision using linked list)
    public void put(K key,V value){
        int index = getIndex(key);
        Node<K,V> current = buckets[index];
        //Update if key already exists
        while(current!=null){
            if(Objects.equals(current.key,key)){
                current.value = value;  //update
                return;
            }
            current = current.next;
        }

        ///  Insert at head (0(1))

       Node<K,V> newNode = new Node<>(key,value);
        newNode.next = buckets[index];
        buckets[index]= newNode;
        size++;
        /// check loadFactor
        if(size>capacity * 0.75){
            resize();
        }

    }

    /// 6. Reterive Value
    public V get(K key){
        int index = getIndex(key);
        Node<K,V> current = buckets[index];
        while(current!=null){
            if(Objects.equals(current.key,key)){
                return current.value;
            }
            current = current.next;
        }
        return null;
    }
// 7. Resize: double capacity and rehash entires

    private void resize(){
        Node<K,V>[] oldBuckets = buckets;
        capacity = capacity * 2;
        buckets= (Node<K,V>[]) new Node[capacity];
        size =0;
        for(Node<K,V> head : oldBuckets){
            Node<K,V> current = head;
            while(current!=null){
                put(current.key, current.value); //rehash
                current = current.next;
            }
        }
    }
    public int size(){
        return size;
    }
}
