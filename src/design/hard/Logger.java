package design.hard;
import java.util.*;
public class Logger {
}




class HitCounter {
    private Queue<Integer> hits;
    private int windowSize; // in seconds

    public HitCounter(int windowSize) {
        this.windowSize = windowSize;
        hits = new LinkedList<>();
    }

    public void hit(int timestamp) {
        hits.offer(timestamp);
        clean(timestamp);
    }

    public int getHits(int timestamp) {
        clean(timestamp);
        return hits.size();
    }

    private void clean(int timestamp) {
        while (!hits.isEmpty() && hits.peek() <= timestamp - windowSize) {
            hits.poll();
        }
    }
}

class LoggerDemo {
    public static void main(String[] args) {
        HitCounter counter = new HitCounter(300); // 5-minute window

        System.out.println("Logging hits...");
        counter.hit(1);
        counter.hit(2);
        counter.hit(3);
        counter.hit(301); // outside first 5-min window

        System.out.println("Hits at timestamp 3: " + counter.getHits(3));   // 3 hits
        System.out.println("Hits at timestamp 300: " + counter.getHits(300)); // 3 hits
        System.out.println("Hits at timestamp 301: " + counter.getHits(301)); // 2 hits (1 removed)
        System.out.println("Hits at timestamp 600: " + counter.getHits(600)); // 0 hits (all expired)
    }
}

