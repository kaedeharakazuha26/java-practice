public class Task8 {

    public void geintegervarargssMethod(){
     int result = cumulativeSums(4, 5, 10);
    System.out.println("Total Sum: " + result);

    }

    public static int cumulativeSums(int... numbers) {
        int totalSum = 0;
        for (int num : numbers) {
            int cumulativeSum = 0;
            StringBuilder expression = new StringBuilder();

        for (int i = 1; i <= num; i++) {
             cumulativeSum += i;
            expression.append(i);
            if (i < num) {
                expression.append("+");                }
            }
         //   System.out.println(num + " = (" + expression + ") = " + cumulativeSum);
            totalSum += cumulativeSum;
        }
        return totalSum;
    }
    public static void main(String[] args) {
        Task8 task8 = new Task8();
        task8.geintegervarargssMethod();
    
    }
}