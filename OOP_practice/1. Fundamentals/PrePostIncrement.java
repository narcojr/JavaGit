public class PrePostIncrement {
    public static void main(String[] args) {
        int x = 5;
        int y = x++;                // y is assigned the current value of x, then x is incremented
        System.out.println(x);      // Output: 6
        System.out.println(y);      // Output: 5

        int z = 5;
        System.out.println(++z);    // Output: 6, increments and then prints
        System.out.println(z++);    // Output: 6, prints first then increments
        System.out.println(z);      // Output: 7, after the post-increment
    }
}
