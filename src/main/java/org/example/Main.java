package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
        Logger logger = new LoggerClass();

        Process process1 = new Process(1, System.currentTimeMillis());
        logger.poll();
        logger.start(process1);
        Process process3 = new Process(3, System.currentTimeMillis());
        logger.poll();
        logger.start(process3);
        logger.end(process1);


        Process process2 = new Process(2, System.currentTimeMillis());
        logger.poll();
        logger.start(process2);
        logger.poll();
        logger.end(process3);
        logger.poll();
        logger.end(process2);
        logger.poll();

    }
}
