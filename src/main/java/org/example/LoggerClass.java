package org.example;

import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Map;
import java.util.Queue;

public class LoggerClass implements Logger{
    Map<Integer, Process>processMap;
    Queue<Process> queue;

    public LoggerClass()
    {
        processMap = new HashMap<>();
        queue = new ArrayDeque<>();
    }

    @Override
    public void start(Process process) {
        processMap.put(process.getId(), process);
        processMap.get(process.getId()).setStartTime();
        queue.add(process);
    }

    @Override
    public void end(Process process) {
        Process p1 = processMap.get(process.getId());
        if(p1!=null)
        {
            p1.setEndTime();
        }
    }

    @Override
    public void poll() {
        Process process = queue.peek();
        if(process==null || process.getEnd()==null)
        {
            System.out.println("Task is empty or not completed yet");
            return;
        }
        System.out.println(process.getId() + "with start Time" + process.getStart() + " is completed");
        queue.poll();
        processMap.remove(process.getId());
    }
}
