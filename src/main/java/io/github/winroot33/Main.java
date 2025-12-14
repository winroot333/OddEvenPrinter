package io.github.winroot33;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        int maxNumberToPrint = 500;

        NumberPrinter oddPrinter = new NumberPrinter(maxNumberToPrint, false);
        NumberPrinter evenPrinter = new NumberPrinter(maxNumberToPrint, true);

        Thread oddThread = new Thread(oddPrinter);
        Thread evenThread = new Thread(evenPrinter);

        oddThread.start();
        evenThread.start();

        oddThread.join();
        evenThread.join();
        System.out.println("Work Finished");
    }
}