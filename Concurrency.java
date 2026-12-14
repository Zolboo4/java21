
import java.util.concurrent.*;

public class Concurrency {

    private static int counter = 0;

    public static void main(String... used) throws Exception {
        try (var service = Executors.newSingleThreadExecutor()) {
            Future<?> result = service.submit(() -> {
                for (int i = 0; i < 1_000_000; i++)
                    counter++;

            });
            result.get(10, TimeUnit.SECONDS);
            System.out.println("Reached");

        } catch (TimeoutException e) {
            System.out.println("Not reached in time");
        }
    }

}