import java.util.Scanner;
public class Koko_Eating_Bananas {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Piles ka size enter karein: ");
        int n = sc.nextInt();
        int[] piles = new int[n];
        System.out.println(n + " piles ki values enter karein:");
        for (int i = 0; i < n; i++) {
            piles[i] = sc.nextInt();
        }
        System.out.print("Total hours (h) enter karein: ");
        int h = sc.nextInt();
        int result = minEatingSpeed(piles, h);
        System.out.println("Minimum eating speed (k): " + result);
        
        sc.close();
    }
    public static int minEatingSpeed(int[] piles, int h) {
        int low = 1, high = 0;
        for (int pile : piles) {
            high = Math.max(high, pile);
        }
        int ans = high;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (canEatInTime(piles, h, mid)) {
                ans = mid;
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        return ans;
    }
    private static boolean canEatInTime(int[] piles, int h, int k) {
        long totalHours = 0;
        for (int pile : piles) {
            totalHours += (pile + k - 1) / k;
        }
        return totalHours <= h;
    }
}
