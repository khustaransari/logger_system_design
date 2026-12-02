package org.example;

public interface Logger {
    public void start(Process process);
    public void end(Process process);
    public void poll();
}
