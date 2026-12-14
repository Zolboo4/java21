public class PrimitiveStream {

    public static void main(String[] args) {
        // IntStream
        int sum = java.util.stream.IntStream.of(1, 2, 3, 4, 5).sum();
        System.out.println("Sum: " + sum);

        // LongStream
        long product = java.util.stream.LongStream.of(1L, 2L, 3L, 4L, 5L).reduce(1L, (a, b) -> a * b);
        System.out.println("Product: " + product);

        // DoubleStream
        double average = java.util.stream.DoubleStream.of(1.0, 2.0, 3.0, 4.0, 5.0).average().orElse(0.0);
        System.out.println("Average: " + average);
    }
}
