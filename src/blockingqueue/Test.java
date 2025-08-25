package blockingqueue;


import java.util.concurrent.ArrayBlockingQueue;

public class Test {
    public static void main(String[] args) throws InterruptedException {
        ArrayBlockingQueue arrayBlockingQueue = new ArrayBlockingQueue(2);
        arrayBlockingQueue.offer(1);
        arrayBlockingQueue.put("2");
        System.out.println("满了");
        arrayBlockingQueue.put("3");
        for (Object o : arrayBlockingQueue) {
            System.out.println(o);
        }
    }
}
