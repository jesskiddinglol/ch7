

public class ch7
{
    
    public static void main (String [] args) {
        int [] a = {7,3};
        System.out.println(indexOfMax(a));
        //printSieve(sieve(10));
        //System.out.println(areFactors(24, a));
        System.out.println(arePrimeFactors(21, a));
        //printHistogram(letterHist("hello"));
        System.out.println(isAnagram("least most", "Mots stale!"));
    }
    
     //historgram looping through string using a charAt
    //making an array with 26 they can count the letters in a string
    //go through one letter at a time, pull it out and add to the
    // corresponding array 
   
    //for(int i = 0; i < str.length(); i ++ ){
    //char ch = str.charAt(i);
    //int index = ch-'a' will convert it to an index if index a
    //index = i;
    //}
    public static boolean isAnagram(String first1, String second1) {
        int index = 0;
        int index2 = 0;
        int [] count1 = new int [26];
        int [] count2 = new int [26];
        boolean check = true;
        
        String first = first1.toLowerCase();
        String second = second1.toLowerCase();
        
       
        for(int i = 0; i < first.length(); i ++) {
            char ch = first.charAt(i);
            index = ch - 'a';
            if(ch >= 'a' && ch <= 'z') {
            count1[index]++;
        }
        }
        
        for(int i = 0; i < second.length(); i ++) {
            char ch = second.charAt(i);
            index2 = ch- 'a';
            if(ch >= 'a' && ch <= 'z') {
            count2[index2] ++;
        }
        }
        
        for(int i = 0; i < 26; i ++) {
            if(count1[i] != count2[i]) {
                check = false;
                break;
            } 
        }
        return check;
    }
    public static void printHistogram (int [] letterHist) {
        for(int i = 0; i < letterHist.length; i ++) {
            System.out.print( letterHist[i] + " ");
        }
    }
    
    public static int [] letterHist (String a) {
        
        int [] letters = new int [26];
        a = a.toLowerCase();
        
        for(int i = 0; i < a.length(); i ++) {
            char ch = a.charAt(i);
            int index = ch - 'a';
            letters[index] = letters[index] + 1;
        }
        return letters;
    
    }
    
    public static boolean arePrimeFactors (int n, int [] b) {
     boolean [] check = sieve(n);
     int product = 1;
     for(int i = 0; i < b.length; i ++) {
         if(check[b[i]] == false) {
             return false;
         }
         product = product*b[i];
     }
     return product == n;
    }
    
    public static boolean areFactors (int n, int [] b) {
        for(int i = 0; i < b.length; i ++){
            if( n % b [i]!= 0) {
                return false;
            }
        }
        return true;
    }
    
    public static void printSieve(boolean [] sieve) {
        for(int i = 0; i < sieve.length; i ++) {
            System.out.println(i + ":" + sieve[i]);
        }
    }
    
     public static boolean [] sieve (int n) {
        //n = 7
        boolean [] sieve = new boolean [n];
        int idx = 0;
        for(int i = 0; i < n; i ++) {
            sieve[i] = true;
        }
        sieve[0] = false;
        sieve[1] = false;
        int i = 0;
        while (i < n) {
        while( sieve[i] == false && i < n-1) {
            i ++;
        } //big numbers
        idx = i;
        while(i< n - idx) { //mutliples
            i = i + idx;
                sieve[i] = false;
        }
        i = idx+1;
    }
        return sieve;
    }
    
    public static int indexOfMax(int [] nums) {
        int n = Integer.MIN_VALUE;
        int idx = 0;
        
        for(int i = 0; i < nums.length; i ++) {
           if(nums[i] > n) {
               n = nums[i];
               idx = i;
           }
        }
        
        return idx;
    }
    

    
   
    
   
}