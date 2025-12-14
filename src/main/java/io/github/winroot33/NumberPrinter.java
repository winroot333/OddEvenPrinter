package io.github.winroot33;

import lombok.RequiredArgsConstructor;
import lombok.SneakyThrows;

/**
 * Класс для вывода четных или нечетных чисел
 */
@RequiredArgsConstructor
public class NumberPrinter implements Runnable {

    private static final Object lock = new Object();
    private static int number;

    private final int maxNumber;
    private final boolean sendEven;

    @SneakyThrows
    @Override
    public void run() {
        synchronized (lock) {
            while (number <= maxNumber) {
                if ((number % 2 == 0) != sendEven) {
                    lock.wait();
                }

                System.out.printf("Thread: %s\t Even: %s \tNumber: %d\n",
                        Thread.currentThread().getName(), sendEven, number);
                number++;
                lock.notifyAll();
            }
        }
    }

}
