package com.nchu.hot100.problem55;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        ArrayList<List<Integer>> lists = new ArrayList<>();
        int[] arr = new int[numCourses];
        for (int[] prerequisite : prerequisites) {
            arr[prerequisite[0]]++;
        }
        LinkedList<Integer> queue = new LinkedList<>();
        for(int i = 0;i < numCourses;i++) {
            lists.add(new ArrayList<>());
            if(arr[i] == 0) {
                queue.offer(i);
            }
        }
        for (int[] prerequisite : prerequisites) {
            lists.get(prerequisite[1]).add(prerequisite[0]);
        }
        int count = 0;
        while(!queue.isEmpty()) {
            count++;
            Integer poll = queue.poll();
            List<Integer> integers = lists.get(poll);
            for(int next : integers) {
                arr[next]--;
                if(arr[next] == 0) {
                    queue.offer(next);
                }
            }
        }
        return count == numCourses;
    }
}
