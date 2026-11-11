
package com.multithreading;

public class TestThread extends Thread {

    public void run() {

        for (int i = 2; i <= 20; i += 2) {

            System.out.println("Even :" + i);
        }
    }

    public static void main(String[] args) {

        TestThread te = new TestThread();
        TestOdd te1 = new TestOdd();

        te.start();
        te1.start();
    }
}

          class TestOdd extends Thread {

                     public void run() {

                          for (int i = 1; i <= 19; i += 2) {

                              System.out.println("Odd :" + i);
        }
    }
}
