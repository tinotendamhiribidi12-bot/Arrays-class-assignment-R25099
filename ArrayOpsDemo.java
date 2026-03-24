class ArrayAnalyzer {

    public static int computeTotal(int[] data) {
        int sum = 0;
        for (int value : data) {
            sum += value;
        }
        return sum;
    }

    public static double computeAverage(int[] data) {
        return (double) computeTotal(data) / data.length;
    }

    public static int findMax(int[] data) {
        int max = data[0];
        for (int value : data) {
            if (value > max) {
                max = value;
            }
        }
        return max;
    }

    public static int findMin(int[] data) {
        int min = data[0];
        for (int value : data) {
            if (value < min) {
                min = value;
            }
        }
        return min;
    }
}

public class ArrayOpsDemo {
    public static void main(String[] args) {

        int[] sampleData = {20,30, 25, 10, 18, 9}; // Test data

        System.out.println("Array Analysis Results");

        System.out.println("Total: " + ArrayAnalyzer.computeTotal(sampleData));
        System.out.println("Average: " + ArrayAnalyzer.computeAverage(sampleData));
        System.out.println("Highest: " + ArrayAnalyzer.findMax(sampleData));
        System.out.println("Lowest: " + ArrayAnalyzer.findMin(sampleData));
    }
}
