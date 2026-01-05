public class PartB {
    public static void main(String[] args) {
        double[] val = {2.2, 1.0, 3.7, 4.1, 88.0};
        double sum = 0;
        for (double num : val) {
            System.out.println(num);
            sum += num;
        }
        double avg = sum / val.length;
        System.out.println("Avg = " + avg);
    }
}