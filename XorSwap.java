public class XorSwap {
    public static void main(String[] args) {

        int a = 10;
        int b = 20;

	System.out.println("XOR => Exclusive OR | Bitwise operator ^");
        System.out.println("Before Swap");
        System.out.println("a = " + a);
        System.out.println("b = " + b);

        // Swap using XOR
        a = a ^ b;
        System.out.println("\nDuring Swap a = " + a);
        b = a ^ b;
        System.out.println("During Swap b = " + b);
        a = a ^ b;
        System.out.println("During Swap last line a = " + a);

        System.out.println("\nAfter Swap");
        System.out.println("a = " + a);
        System.out.println("b = " + b);
    }
}