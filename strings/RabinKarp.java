package strings;
import java.util.*;
class RabinKarp{
    final int d = 256; // base (number of possible characters)
    final int q = 101; // prime modulus for hashing

    public int RKAlgorithm(String str, String pat){
        str = str.toLowerCase();
        pat = pat.toLowerCase();
        int M = str.length();
        int N = pat.length();
        int idx = -1;
        if(N > M || N == 0 || M == 0){
            return idx;
        }

        int h = 1;
        for(int i = 0; i < N - 1; i++)
            h = (h * d) % q;

        int p = 0; // hash for pattern
        int t = 0; // hash for text window

        // Calculate initial hash values
        for(int i = 0; i < N; i++){
            p = (d * p + pat.charAt(i)) % q;
            t = (d * t + str.charAt(i)) % q;
        }

        // Slide the pattern over text
        for(int i = 0; i <= M - N; i++){
            if(p == t){
                // Check actual substring
                boolean match = true;
                for(int j = 0; j < N; j++){
                    if(str.charAt(i + j) != pat.charAt(j)){
                        match = false;
                        break;
                    }
                }
                if(match)
                    return i;
            }
            // Rolling hash update
            if(i < M - N){
                t = (d * (t - str.charAt(i) * h) + str.charAt(i + N)) % q;
                if(t < 0)
                    t = (t + q);
            }
        }
        return idx;
    }

    public static void main(String args[]){
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter the string:");
        String str=sc.nextLine();
        System.out.println("Enter the Pattern:");
        String pat=sc.nextLine();
        RabinKarp obj=new RabinKarp();
        int idx=obj.RKAlgorithm(str,pat);
        System.out.println("index is: " + idx);
        sc.close();
    }
}