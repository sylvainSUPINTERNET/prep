package com.prep.bank.services;

import org.junit.jupiter.api.Test;

import java.util.*;


public class Leetcode {

    @Test
    public void mergeInterval() {

        int[][] input = {{1,3},{2,6},{8,10},{15,18}};
        // expected output: {{1,6},{8,10},{15,18}}

        Arrays.sort(input, Comparator.comparingInt(a -> a[0]));

        List<int[]> intervals = new ArrayList<>();

        for ( int i = 0; i < input.length; i++ ) {
           if ( i == 0 ) {
               intervals.add(input[i]);
           } else {
               int[] lastInserted = intervals.getLast();
               if ( input[i][0] <= lastInserted[1] ) {
                   lastInserted[0] = Math.min(lastInserted[0], input[i][0]);
                   lastInserted[1] = Math.max(lastInserted[1], input[i][1]);
               } else {
                   intervals.add(input[i]);
               }
           }

        }
    }

    @Test
    public void LRU() {
        // LinkedHashMap is forbidden (accessOrder = true .. removeEldestEntry() too easy)

    }
}

class LRUCache {
    private int capacity;
    Map<Integer, Integer> mapKey;
    Set<Integer> queue;

    public LRUCache(int capacity) {
        this.capacity = capacity > 0 ? capacity : 1;
        this.mapKey = new HashMap<>();
        this.queue = new LinkedHashSet<>();
    }

    public int get(int key) {
        return mapKey.get(key);
    }

    public void put(int key, int value) {

        this.queue.add(key);
        this.mapKey.put(key, value);




        /*
        if ( mapKey.size() > capacity ) {
            // remove the least recently used entry

        }
        mapKey.computeIfAbsent(key, k -> value);
        */
    }
}
