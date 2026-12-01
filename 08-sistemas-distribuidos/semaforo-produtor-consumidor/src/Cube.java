import java.util.concurrent.Semaphore;

public class Cube {
	private int content = -1;
	public static final int LOOPS = 10;

	private final Semaphore producerSemaphore = new Semaphore(1);
	private final Semaphore consumerSemaphore = new Semaphore(0);

	public int get(String consumer) {
		try {
			consumerSemaphore.acquire();
			System.out.printf("\nConsumidor %s consumiu %d", consumer, content);
			producerSemaphore.release();
		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
		}
		return content;
	}

	public void set(String producer, int value) {
		try {
			producerSemaphore.acquire();
			content = value;
			System.err.printf("\nProdutor %s produziu %d", producer, content);
			consumerSemaphore.release();
		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
		}
	}
}