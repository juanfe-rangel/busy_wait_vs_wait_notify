package edu.eci.arsw.pc;

import java.util.ArrayDeque;
import java.util.Deque;

public final class BusySpinQueue<T> {
  private final Deque<T> q = new ArrayDeque<>();
  private final int capacity;

  public BusySpinQueue(int capacity) {
    if (capacity <= 0)
      throw new IllegalArgumentException("capacity must be > 0");
    this.capacity = capacity;
  }

  public void put(T item) throws InterruptedException {
    synchronized (this) {
      while (q.size() == capacity) {
        wait();
      }
      q.addLast(item);
      notifyAll();
    }
  }

  public T take() throws InterruptedException {
    synchronized (this) {
      while (q.isEmpty()) {
        wait();
      }
      T item = q.removeFirst();
      notifyAll();
      return item;
    }
  }

  public synchronized int size() {
    return q.size();
  }
}
