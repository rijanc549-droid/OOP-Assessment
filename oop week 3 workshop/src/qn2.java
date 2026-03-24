public class qn2 {
    public static void main(String[] args) {
        float[] arr = {1.5f, 2.5f, 3.5f};
        float sum = 0;

        for (float num : arr) {
            sum += num;
        }

        float avg = sum / arr.length;

        System.out.println("Sum = " + sum);
        System.out.println("Average = " + avg);
    }
}