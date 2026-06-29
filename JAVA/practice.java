//REVERSE VOWEL
//import java.util.*;
//class vowel {
//    public  static void main(String args[]){
//        Scanner sc=new Scanner(System.in);
//        String input=sc.nextLine();
//        String result=reverse(input);
//        System.out.println("Output: " + result);
//    }
//    private static String reverse(String ste){
//        String vowels="AEIOUaeiou";
//        Set<Character>vowelset=new HashSet<>();
//        for(char c:vowels.toCharArray()){
//            vowelset.add(c);
//        }
//        char[] chars=ste.toCharArray();
//        int left=0,right=chars.length-1;
//        while(left<right){
//            while(left<right && !vowelset.contains((chars[left]))){
//                left++;
//            }
//            while(left<right && !vowelset.contains(chars[right])){
//                right--;
//            }
//            if(left < right){
//                char temp=chars[left];
//                chars[left]=chars[right];
//                chars[right]=temp;
//                left++;
//                right--;
//            }
//        }
//        return  new String(chars);
//
//    }
//}

////SUM TWO NUMBERS TO ADD UP TO GIVEN TARGET
//import java.util.HashMap;
//import java.util.Map;
//
//class TwoSum {
//    public static int[] twoSum(int[] nums, int target) {
//        // Create a hash map to store the elements we have seen so far and their indices
//        Map<Integer, Integer> map = new HashMap<>();
//
//        // Iterate through the array
//        for (int i = 0; i < nums.length; i++) {
//            int complement = target - nums[i];
//
//            // Check if the complement exists in the map
//            if (map.containsKey(complement)) {
//                // If it exists, return the indices of the complement and the current number
//                return new int[] { map.get(complement), i };
//            } else {
//                // If the complement does not exist, add the current number and its index to the map
//                map.put(nums[i], i);
//            }
//        }
//
//        // If no solution is found, throw an exception
//        throw new IllegalArgumentException("No two sum solution");
//    }
//
//    public static void main(String[] args) {
//        int[] nums1 = {2, 7, 11, 15};
//        int target1 = 9;
//        int[] result1 = twoSum(nums1, target1);
//        System.out.println("Output: [" + result1[0] + "," + result1[1] + "]");
//
//        int[] nums2 = {3, 2, 4};
//        int target2 = 6;
//        int[] result2 = twoSum(nums2, target2);
//        System.out.println("Output: [" + result2[0] + "," + result2[1] + "]");
//
//        int[] nums3 = {3, 3};
//        int target3 = 6;
//        int[] result3 = twoSum(nums3, target3);
//        System.out.println("Output: [" + result3[0] + "," + result3[1] + "]");
//    }
//}
