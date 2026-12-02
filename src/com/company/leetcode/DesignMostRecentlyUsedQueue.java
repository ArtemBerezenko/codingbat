package com.company.leetcode;


import java.util.ArrayDeque;
import java.util.Queue;

public class DesignMostRecentlyUsedQueue {
    static class MRUQueue {
        private Queue<Integer> queue = new ArrayDeque<>();

        public MRUQueue(int n) {
            for (int i = 1; i <= n; i++) {
                queue.add(i);
            }
        }

        public int fetch(int k) {
            int result = 0;
            Queue<Integer> modified = new ArrayDeque<>();
            int i = 1;
            while (!queue.isEmpty()) {
                if (i != k) {
                    modified.add(queue.poll());
                } else {
                    result = queue.poll();
                }
                i++;
            }
            queue = modified;
            queue.add(result);
            return result;
        }
    }

    static void main() {
        var queue = new MRUQueue(8);
        System.out.println(queue.fetch(3));
        System.out.println(queue.fetch(5));
        System.out.println(queue.fetch(2));
        System.out.println(queue.fetch(8));
    }
}
