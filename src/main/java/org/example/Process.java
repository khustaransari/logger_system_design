package org.example;

import lombok.Getter;

@Getter
public class Process {
    private int id;
    private Long start;
    private Long end;

    public Process(int id, Long start)
    {
        this.id = id;
        this.start = start;
        this.end = null;
    }
    public void setEndTime()
    {
        end = System.currentTimeMillis();
    }
    public void setStartTime()
    {
        start = System.currentTimeMillis();
    }

}
