public class BitManipulationTricks {

    public static void main(String[] args) {

        // 1. Swap Two Numbers Without a Third Variable
        int a = 5, b = 6;
        a = a ^ b;
        b = a ^ b; // b becomes 5 (original a)
        a = a ^ b; // a becomes 6 (original b)
        System.out.println("1. Swap: a = " + a + ", b = " + b);

        // 2. Check if the i-th Bit is Set or Not
        int n2 = 13; // Binary: 1101
        System.out.println("2. Check bit (Left Shift, i=2): " + isBitSetLeftShift(n2, 2));   // true
        System.out.println("   Check bit (Right Shift, i=1): " + isBitSetRightShift(n2, 1)); // false

        // 3. Set the i-th Bit
        int n3 = 9; // Binary: 1001
        System.out.println("3. Set bit (i=2): " + setIthBit(n3, 2)); // 13 (Binary: 1101)

        // 4. Clear the i-th Bit
        int n4 = 13; // Binary: 1101
        System.out.println("4. Clear bit (i=2): " + clearIthBit(n4, 2)); // 9 (Binary: 1001)

        // 5. Toggle the i-th Bit
        int n5 = 13; // Binary: 1101
        System.out.println("5. Toggle bit (i=2): " + toggleIthBit(n5, 2)); // 9  (Binary: 1001)
        System.out.println("   Toggle bit (i=1): " + toggleIthBit(n5, 1)); // 15 (Binary: 1111)

        // 6. Remove the Last (Rightmost) Set Bit
        int n6 = 40; // Binary: 101000
        System.out.println("6. Remove last set bit: " + removeRightmostSetBit(n6)); // 32 (Binary: 100000)

        // 7. Check if a Number is a Power of 2
        System.out.println("7. Is 16 power of 2: " + isPowerOfTwo(16)); // true
        System.out.println("   Is 13 power of 2: " + isPowerOfTwo(13)); // false

        // 8. Count the Number of Set Bits
        int n8 = 84; // Binary: 1010100 (3 set bits)
        System.out.println("8. Count set bits (Loop): " + countBitsLoop(n8));       // 3
        System.out.println("   Count set bits (Optimal): " + countBitsOptimal(n8)); // 3
    }

    // 2. Check if the i-th Bit is Set or Not (Left Shift)
    public static boolean isBitSetLeftShift(int n, int i) {
        return (n & (1 << i)) != 0;
    }

    // 2. Check if the i-th Bit is Set or Not (Right Shift)
    public static boolean isBitSetRightShift(int n, int i) {
        return ((n >> i) & 1) == 1;
    }

    // 3. Set the i-th Bit
    public static int setIthBit(int n, int i) {
        return n | (1 << i);
    }

    // 4. Clear the i-th Bit
    public static int clearIthBit(int n, int i) {
        return n & ~(1 << i);
    }

    // 5. Toggle the i-th Bit
    public static int toggleIthBit(int n, int i) {
        return n ^ (1 << i);
    }

    // 6. Remove the Last (Rightmost) Set Bit
    public static int removeRightmostSetBit(int n) {
        return n & (n - 1);
    }

    // 7. Check if a Number is a Power of 2
    public static boolean isPowerOfTwo(int n) {
        return n > 0 && (n & (n - 1)) == 0;
    }

    // 8. Count the Number of Set Bits (Bitwise Division Loop - O(log n))
    public static int countBitsLoop(int n) {
        int count = 0;
        while (n > 0) {
            count += (n & 1);
            n = n >> 1;
        }
        return count;
    }

    // 8. Count the Number of Set Bits (Brian Kernighan's Algorithm - O(number of set bits))
    public static int countBitsOptimal(int n) {
        int count = 0;
        while (n != 0) {
            n = n & (n - 1);
            count++;
        }
        return count;
    }
}
