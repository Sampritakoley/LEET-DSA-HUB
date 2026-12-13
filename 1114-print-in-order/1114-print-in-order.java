
import java.util.concurrent.CountDownLatch;

class Foo {

    private CountDownLatch firstDone =
        new CountDownLatch(1);

    private CountDownLatch secondDone =
        new CountDownLatch(1);

    public Foo() {
    }

    public void first(Runnable printFirst)
        throws InterruptedException {

        printFirst.run();
        firstDone.countDown();
    }

    public void second(Runnable printSecond)
        throws InterruptedException {
        firstDone.await();

        printSecond.run();
        secondDone.countDown();
    }

    public void third(Runnable printThird)
        throws InterruptedException {
        secondDone.await();

        printThird.run();
    }
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna