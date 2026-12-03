package br.com.mareanalitica.leetcode.grafo;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;

/** 207. Course Schedule: https://leetcode.com/problems/course-schedule/ */
public class CourseSchedule {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        List<List<Integer>> liberam = new ArrayList<>();
        for (int i = 0; i < numCourses; i++) liberam.add(new ArrayList<>());
        int[] faltam = new int[numCourses];
        for (int[] p : prerequisites) {
            liberam.get(p[1]).add(p[0]); // fazer p[1] ajuda a liberar p[0]
            faltam[p[0]]++;
        }

        Queue<Integer> prontos = new ArrayDeque<>();
        for (int curso = 0; curso < numCourses; curso++) {
            if (faltam[curso] == 0) prontos.add(curso);
        }
        int feitos = 0;
        while (!prontos.isEmpty()) {
            int curso = prontos.poll();
            feitos++;
            for (int seguinte : liberam.get(curso)) {
                if (--faltam[seguinte] == 0) prontos.add(seguinte);
            }
        }
        return feitos == numCourses;
    }
}
