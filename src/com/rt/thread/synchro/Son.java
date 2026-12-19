package com.rt.thread.synchro;

public class Son extends Thread {

    TV tv;

    Son(TV tv) {
        this.tv = tv;
    }

    public void run() {
        tv.watch("Son", "Cartoon");
    }
}