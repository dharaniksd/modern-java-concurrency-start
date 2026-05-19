package com.modernjava.threads;

import com.modernjava.util.CommonUtil;
import static com.modernjava.util.LoggerUtil.log;

public class ExploreThreads {
    public static void doSomeWork() {
        log("started doSomeWork");
        CommonUtil.sleep(1000);
        log("finished doSomeWork");

    }

    public static void main(String[] args) {
        var thread1 = Thread.ofPlatform().name("t1");
        var thread2 = Thread.ofPlatform().name("t2");
        var thread3 = Thread.ofPlatform().name("t3").unstarted(()->ExploreThreads.doSomeWork());

        thread1.start(()->{
            log("started thread1");
        });

        thread2.start(ExploreThreads::doSomeWork);
        thread3.start();
        log("main thread is doing some work");
    }
}
