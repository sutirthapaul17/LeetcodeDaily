package Dec;


//Q.first matching character from both ends
public class Dec4 {
//    public int firstMatchingIndex(String s) {
//        int n = s.length();
//
//        for(int i=0;i<n;i++){
//            if(s.charAt(i) == s.charAt(n-i-1)) return i;
//        }
//        return -1;
//    }

    //Can reduce the redundant chack to optimize
    public int firstMatchingIndex(String s) {
        int n = s.length();

        for(int i=0;i<= n/2;i++){
            if(s.charAt(i) == s.charAt(n-i-1)) return i;
        }
        return -1;
    }

}
