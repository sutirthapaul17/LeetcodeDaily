package Dec;


// Ugly number III
public class Dec1 {
    //TLE
//    public int nthUglyNumber(int n, int a, int b, int c) {
//        int[] ans = new int[n];
//
//        int i = 1;
//        int idx = 0;
//
//        while (idx < n) {
//            if (i % a == 0 || i % b == 0 || i % c == 0) {
//                ans[idx++] = i;
//            }
//            i++;
//        }
//
//        return ans[n - 1];
//    }

    //Binary Search on answer

    public int nthUglyNumber(int n, int a, int b, int c) {
        long ab = lcm(a,b);
        long bc = lcm(b,c);
        long ac = lcm(a,c);
        long abc = lcm(ab,c);

        long low = 1;
        long high = (long)n*Math.min(a,Math.min(b,c));

        while(low < high){
            long mid = low + (high-low)/2;

            long count = mid/a + mid/b + mid/c - mid/ab - mid/bc - mid/ac + mid/abc;

            if(count >= n){
                high = mid;
            }else{
                low = mid + 1;
            }
        }
        return (int)low;
    }
    long lcm(long a,long b){
        return (a/gcd(a,b))*b;
    }
    long gcd(long a,long b){
        if(b==0) return a;
        return gcd(b,a % b);
    }

}
