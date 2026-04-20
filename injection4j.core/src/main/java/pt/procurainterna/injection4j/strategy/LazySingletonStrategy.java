package pt.procurainterna.injection4j.strategy;

import java.util.concurrent.locks.ReentrantLock;
import pt.procurainterna.injection4j.fetcher.Fetcher;

public class LazySingletonStrategy<T> implements Strategy<T> {

    private final ReentrantLock lock = new ReentrantLock();

    private T value;
    private volatile boolean executed = false;

    private final Strategy<T> strategy;

    public LazySingletonStrategy(Strategy<T> strategy) {
        this.strategy = strategy;
    }

    @Override
    public T execute(Fetcher fetcher) {
        if (!this.executed) {
            this.lock.lock();
            try {
                if (!this.executed) {
                    this.value = this.strategy.execute(fetcher);
                    this.executed = true;
                }
            } finally {
                this.lock.unlock();
            }
        }

        return this.value;
    }

}
