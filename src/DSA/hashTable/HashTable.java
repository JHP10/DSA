package DSA.hashTable;

import java.util.*;

public class HashTable {
    private int size = 7; // size of the array we are using for the address space
    private Node[] dataMap;

    public HashTable(){
        dataMap = new Node[size];
    }

    class Node{
        String key;
        int value;
        Node next;

        Node(String key, int value){
            this.key=key;
            this.value=value;
        }
    }


    public void printTable(){
        for (int i = 0; i < dataMap.length; i++) {
            System.out.println(i + ":");
            Node temp = dataMap[i];
            while(temp!=null){
                System.out.println(" {"+temp.key + "= "+ temp.value + "}");
                temp = temp.next;
            }
        }
    }

    private int hash(String key){
        int hash = 0;
        char[] keychar = key.toCharArray();
        for(int i = 0; i < keychar.length; i++) {
            hash = (hash+keychar[i]*23)% dataMap.length;
        }
        return hash;
    }

    public void set(String key, int value){
        int index = hash(key);
        Node newNode = new Node(key,value);
        if(dataMap[index]==null){
            dataMap[index]=newNode;
        }
        else{
            Node temp = dataMap[index];
            while(temp.next!=null){
            temp = temp.next;
            }
            temp.next = newNode;
        }
    }

    public int get(String key){
        int index = hash(key);
        Node temp = dataMap[index];
        while(temp!=null){
            if(temp.key.equals(key)) { //equals checks the content, we can use ==
                return temp.value;
            }
            temp = temp.next;
        }
        return 0;
    }

    public ArrayList<String> keys(){
        ArrayList<String> allkeys = new ArrayList<>();
        for (int i = 0; i < dataMap.length; i++) {
            Node temp = dataMap[i];
            while(temp!=null){
                allkeys.add(temp.key);
                temp = temp.next;
            }
        }

        return allkeys;
    }


    public void setTestOwn(String key, int value){
        int index = hash(key);
        Node newNode = new Node(key,value);
        if(dataMap[index]==null) dataMap[index] = newNode;
        else{
            Node temp = dataMap[index];
            while(temp!=null){
                if(temp.key == newNode.key) {
                    temp.value = newNode.value;
                    break;}
                if (temp.next!=null) { temp = temp.next;}
                else {
                    temp.next = newNode;
                    temp = temp.next.next;
                }
            }

        }
    }

    public void setSolution(String key, int value) {
        int index = hash(key);
        Node newNode = new Node(key, value);

        if (dataMap[index] == null) {
            dataMap[index] = newNode;
        } else {
            Node temp = dataMap[index];
            if (temp.key.equals(key)) {
                temp.value += value;
                return;
            }
            while (temp.next != null) {
                temp = temp.next;
                if (temp.key.equals(key)) {
                    temp.value += value;
                    return;
                }
            }
            temp.next = newNode;
        }
    }

    public static Boolean itemInCommon(int[] array1, int[] array2){
        HashMap<Integer,Boolean> map = new HashMap<>();
        for(int item1 : array1){
            map.put(item1,true);
        }
        for(int item2 : array2){
            if(map.get(item2)!=null) return true;
        }

        return false;
    }


    public static List<Integer> findDuplicatesOwn(int[] nums){
        Map<Integer,Integer> map = new HashMap<>();
        ArrayList<Integer> result = new ArrayList<>();
        for(int num: nums){
            if(map.get(num)!=null){
                int value = map.get(num);
                map.replace(num, value+1);
            }
            else{
                map.put(num,1);
            }
        }

        for(Map.Entry<Integer,Integer> e : map.entrySet()){
            if(e.getValue()>1){
                result.add(e.getKey());
            }
        }
        return result;
    }


    public static List<Integer> findDuplicates(int[] nums) {
        Map<Integer, Integer> numCounts = new HashMap<>();
        for (int num : nums) {
            numCounts.put(num, numCounts.getOrDefault(num, 0) + 1);
        }
        List<Integer> duplicates = new ArrayList<>();
        for (Map.Entry<Integer, Integer> entry : numCounts.entrySet()) {
            if (entry.getValue() > 1) {
                duplicates.add(entry.getKey());
            }
        }
        return duplicates;
    }


    public static Character firstNonRepeatingChar(String string){
        HashMap<Character, Integer> map = new HashMap<>();
        // char[] ch = string.toCharArray();

        for(char ch: string.toCharArray()){
            map.put(ch, map.getOrDefault(ch, 0)+1);
        }
        // for(Map.Entry<Character,Integer> entry: map.entrySet()){ // doesnt work because hashmap doesn't maintain the order..
        //     if(entry.getValue()==1) return entry.getKey();
        // }
        for(int i =0; i<string.length();i++){
            char c = string.charAt(i);
            if (map.get(c) == 1) {
                return c;
            }}
        return null;
    }


    public static List<List<String>> groupAnagramsOwn(String[] strings){
        HashMap<String, List<String>> map = new HashMap<>();
        List<List<String>> result = new ArrayList<>();


        for(String string: strings){
            char[] ch = string.toCharArray();
            Arrays.sort(ch);
            //   String sorted = ch.toString();
            String sorted = new String(ch);
            if(map.get(sorted)!=null){
                List<String> value = new ArrayList<>();
                value=map.get(sorted);
                value.add(string);
                map.put(sorted, value);
            }
            else{
                List<String> value = new ArrayList<>();
                value.add(string);
                map.put(sorted,value);
            }
        }
        for(String key: map.keySet()){
            result.add(map.get(key));
        }

        return result;
    }

    public static List<List<String>> groupAnagrams(String[] strings) {
        Map<String, List<String>> anagramGroups = new HashMap<>();

        for (String string : strings) {
            char[] chars = string.toCharArray();
            Arrays.sort(chars);
            String canonical = new String(chars);

            if (anagramGroups.containsKey(canonical)) {
                anagramGroups.get(canonical).add(string);
            } else {
                List<String> group = new ArrayList<>();
                group.add(string);
                anagramGroups.put(canonical, group);
            }
        }

        return new ArrayList<>(anagramGroups.values());
    }


    public static int[] twoSumOwn(int[] nums, int target){
        HashMap<Integer, Integer> map = new HashMap<>();
        int[] result = {};
        for(int i= 0; i< nums.length; i++){
            if(map.get(target-nums[i])!=null){
                map.put(nums[i],i);
                return new int[]{map.get(target-nums[i]),map.get(nums[i])};
            }
            else{
                map.put(nums[i],i);
            }
        }
        return result;
    }


    public static int[] twoSum(int[] nums, int target) {
        // Create a map to store numbers and their indices
        Map<Integer, Integer> numMap = new HashMap<>();

        // Iterate over each number in the input array
        for (int i = 0; i < nums.length; i++) {
            // Get the current number
            int num = nums[i];
            // Calculate the complement needed to reach the target
            int complement = target - num;

            // Check if the map contains the complement
            if (numMap.containsKey(complement)) {
                // Return the indices of the complement and current number
                return new int[]{numMap.get(complement), i};
            }
            // Store the current number and its index in the map
            numMap.put(num, i);
        }

        // Return an empty array if no pair was found
        return new int[]{};
    }


    public static int[] subarraySumOwn(int[] nums, int target){
        Map<Integer,Integer> map = new HashMap<>();
        map.put(0,-1);
        int currentSum = 0;
        for(int i=0;i<nums.length;i++){
            map.put(nums[i],i); // works but investigate with line 313
            currentSum = currentSum+nums[i];
            if(map.containsKey(currentSum-target)){
                return new int[]{map.get(currentSum-target)+1, map.get(nums[i])};
            }
        }
        return new int[]{};
    }

    public static int[] subarraySum(int[] nums, int target) {
        Map<Integer, Integer> sumIndex = new HashMap<>();
        sumIndex.put(0, -1);
        int currentSum = 0;

        for (int i = 0; i < nums.length; i++) {
            currentSum += nums[i];
            if (sumIndex.containsKey(currentSum - target)) {
                return new int[]{sumIndex.get(currentSum - target) + 1, i};
            }
            sumIndex.put(currentSum, i);
        }

        return new int[]{};
    }


    public static List<Integer> removeDuplicates(List<Integer> myList){
        Set<Integer> set = new HashSet<>(myList);
        return new ArrayList<Integer>(set);
    }


    public static boolean hasUniqueChars(String string){
        Set<Character> set = new HashSet<>();
        for(char ch: string.toCharArray()){
            if(set.contains(ch)) return false;
            else set.add(ch);
        }
        return true;
    }


    public static boolean hasUniqueCharsDSA(String string) {
        Set<Character> charSet = new HashSet<>();

        for (char ch : string.toCharArray()) {
            if (charSet.contains(ch)) {
                return false;
            }
            charSet.add(ch);
        }

        return true;
    }


    public static List<int[]> findPairs(int[] arr1, int[] arr2, int target){
        Set<Integer> set = new HashSet<>();
        for(int num:arr2){
            set.add(num);
        }
        List<int[]> pairResult = new ArrayList<>();

        for(int num: arr1){
            if(set.contains(target-num)) pairResult.add(new int[]{num,target-num});
        }

        return pairResult;
    }


    public static int longestConsecutiveSequence(int[] nums){
        Set<Integer> set = new HashSet<>();
        for(int num:nums){
            set.add(num);
        }
        int longestStreak=0;

        for(int num : set){
            int currentStreak=0;
            if(!set.contains(num-1)) currentStreak=currentStreak+1;
            while(set.contains(num+1)){
                currentStreak = currentStreak+1;
                num=num+1;
            }

            if(currentStreak>longestStreak) longestStreak=currentStreak;
        }

        return longestStreak;
    }


    public static int longestConsecutiveSequenceDSA(int[] nums) {
        Set<Integer> numSet = new HashSet<>();
        for (int num : nums) {
            numSet.add(num);
        }

        int longestStreak = 0;

        for (int num : numSet) {
            if (!numSet.contains(num - 1)) {
                int currentNum = num;
                int currentStreak = 1;

                while (numSet.contains(currentNum + 1)) {
                    currentNum++;
                    currentStreak++;
                }

                longestStreak = Math.max(longestStreak, currentStreak);
            }
        }

        return longestStreak;
    }





}
