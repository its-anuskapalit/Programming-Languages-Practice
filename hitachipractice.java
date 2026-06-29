//import java.util.*;
//class reversed {
//    public static void main(String args[]) {
//        Scanner sc = new Scanner(System.in);
//        String s = sc.nextLine();
//        String s1 = "";
//        for (int i = s.length() - 1; i >= 0; i--) {
//            s1 = s1 + s.charAt(i);
//        }
//        System.out.println(s1);
//        int arr[] = {1, 2, 3, 4, 5};
//        int left = 0;
//        int right = arr.length - 1;
//        while (left < right) {
//            int temp = arr[right];
//            arr[right] = arr[left];
//            arr[left] = temp;
//            left++;
//            right--;
//        }
//        System.out.println(Arrays.toString(arr));
//    }
//}
//class one {
//    public static void main(String[] args) {
//        String s = "I love programming";
//        String[] words = s.split(" ");
//        int left = 0, right = words.length - 1;
//
//        while (left < right) {
//            String temp = words[left];
//            words[left] = words[right];
//            words[right] = temp;
//            left++;
//            right--;
//        }
//
//        String result = String.join(" ", words);
//        System.out.println(result);
//    }
//}

//class Window {
//    static int subarray(int arr[], int k) {
//        int sum = 0;
//        int s = 0, e = 0;
//        int maxS = Integer.MIN_VALUE;
//
//        while (e < arr.length) {
//            sum += arr[e];
//            if (e - s + 1 == k) {
//                maxS = Math.max(maxS, sum);
//                sum -= arr[s]; // remove start element
//                s++;
//            }
//            e++;
//        }
//        return maxS;
//    }
//    public static void main(String[] args) {
//        int arr[] = {2, 1, 5, 1, 3, 2};
//        int result = subarray(arr, 3);
//        System.out.println("Maximum sum of subarray of size 3: " + result);
//    }
//}



//==========STRING PROBLEMS================
//import java.util.*;
//
//class StringProblems {
//
//    // 1. Reverse a string
//    static String reverseString(String s) {
//        return new StringBuilder(s).reverse().toString();
//    }
//
//    // 2. Check if palindrome
//    static boolean isPalindrome(String s) {
//        String rev = reverseString(s);
//        return s.equalsIgnoreCase(rev);
//    }
//
//    // 3. Count vowels, consonants, digits, spaces
//    static void countCharacters(String s) {
//        int vowels = 0, consonants = 0, digits = 0, spaces = 0;
//        s = s.toLowerCase();
//
//        for (char c : s.toCharArray()) {
//            if ("aeiou".indexOf(c) != -1) vowels++;
//            else if (c >= 'a' && c <= 'z') consonants++;
//            else if (Character.isDigit(c)) digits++;
//            else if (c == ' ') spaces++;
//        }
//
//        System.out.println("Vowels: " + vowels);
//        System.out.println("Consonants: " + consonants);
//        System.out.println("Digits: " + digits);
//        System.out.println("Spaces: " + spaces);
//    }
//
//    // 4. Find first non-repeating character
//    static char firstNonRepeating(String s) {
//        Map<Character, Integer> map = new LinkedHashMap<>();
//        for (char c : s.toCharArray()) {
//            map.put(c, map.getOrDefault(c, 0) + 1);
//        }
//        for (Map.Entry<Character, Integer> entry : map.entrySet()) {
//            if (entry.getValue() == 1) return entry.getKey();
//        }
//        return '_'; // return underscore if none
//    }
//
//    // 5. Check if two strings are anagrams
//    static boolean isAnagram(String s1, String s2) {
//        if (s1.length() != s2.length()) return false;
//        char[] a = s1.toCharArray();
//        char[] b = s2.toCharArray();
//        Arrays.sort(a);
//        Arrays.sort(b);
//        return Arrays.equals(a, b);
//    }w
//    // 6. Longest substring without repeating characters
//    static int longestUniqueSubstring(String s) {
//        Set<Character> set = new HashSet<>();
//        int left = 0, maxLen = 0;
//
//        for (int right = 0; right < s.length(); right++) {
//            while (set.contains(s.charAt(right))) {
//                set.remove(s.charAt(left));
//                left++;
//            }
//            set.add(s.charAt(right));
//            maxLen = Math.max(maxLen, right - left + 1);
//        }
//        return maxLen;
//    }
//
//    // Main method to test
//    public static void main(String[] args) {
//        String str = "a man a plan a canal panama";
//        String str2 = "racecar";
//        String str3 = "programming";
//
//        // Reverse & Palindrome
//        System.out.println("Reverse: " + reverseString(str2));
//        System.out.println("Palindrome: " + isPalindrome(str2));
//
//        // Count characters
//        countCharacters("Hello World 123");
//
//        // First non-repeating character
//        System.out.println("First non-repeating: " + firstNonRepeating(str3));
//
//        // Anagram check
//        System.out.println("Anagram: " + isAnagram("listen", "silent"));
//
//        // Longest substring without repeating
//        System.out.println("Longest unique substring length: " + longestUniqueSubstring("abcabcbb"));
//    }
//}

import java.util.HashSet;
import java.util.Set;

//========================Array===================
class Array{
    static void reversed(int[] arr){
        int s=0,e=arr.length-1;
        while(s<e){
            int temp=arr[e];
            arr[e]=arr[s];
            arr[s]=arr[e];
            e--;
            s++;
        }
    }
    static void findminmax(int arr[]){
        int min=Integer.MAX_VALUE;
        int max=Integer.MIN_VALUE;
        for(int i:arr){
            if(i<min) min=i;
            if(i>max) max=i;
        }
        System.out.println("Max: " + max + ", Min: " + min);
    }
    static void rotated(int[] arr,int k){
        int n=arr.length;
        k=k%n;
        reversedA(arr,0,n-1);
        reversedA(arr,0,k-1);
        reversedA(arr,k,n-1);
    }
    static void reversedA(int[] arr,int start,int end){
        while(start<end){
            int tem=arr[end];
            arr[end]=arr[start];
            arr[start]=tem;
            start++;
            end--;
        }
    }
    static void findDuplicates(int[] arr){
        Set<Integer> seen=new HashSet<>();
        Set<Integer> dup=new HashSet<>();
        for(int i:arr){
            if(!seen.add(i)){
                dup.add(i);
            }
        }
        System.out.println("Duplicates: " + dup);
    }
    static int findmissing(int[] arr,int n){
        int expected=n*(n+1)/2;
        int sum=0;
        for(int i:arr) sum+=i;
        return  expected-sum;
    }
    static int maxSum(int[] arr,int k){
        int sum=0,maxS=Integer.MIN_VALUE;
        int s=0,e=0;
        while(e< arr.length){
            sum+=arr[e];
            if(e-s+1==k){
                maxS=Math.max(sum,maxS);
                s++;
            }
            e++;
        }
        return maxS;
    }
    static boolean isPrime(int n){
        if(n<=1) return false;
        for(int i=2;i<=Math.sqrt(n);i++){
            if(n%i==0) return false;
        }
        return false;
    }
    static void fibonacci(int n){
        int a=0,b=1;
        for(int i=0;i<n;i++){
            System.out.println(a);
            int tem=a+b;
            a=b;
            b=tem;
        }
    }
}