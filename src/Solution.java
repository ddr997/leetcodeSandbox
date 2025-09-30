import java.util.*;
import java.util.function.Function;
import java.util.function.IntBinaryOperator;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class Solution {

    public class ListNode {
        int val;
        ListNode next;

        ListNode() {
        }

        ListNode(int val) {
            this.val = val;
        }

        ListNode(int val, ListNode next) {
            this.val = val;
            this.next = next;
        }
    }

    public class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode() {
        }

        TreeNode(int val) {
            this.val = val;
        }

        TreeNode(int val, TreeNode left, TreeNode right) {
            this.val = val;
            this.left = left;
            this.right = right;
        }
    }


    public static void main(String[] args) {

    }

    public static int solution(String S) {
        char[] array = S.toCharArray();
        int left = 0;
        int right = 0;
        if (S == null || S.length() < 3) return 0;

        Map<Character, Integer> letterCount = new HashMap<>();
        for (char c : S.toCharArray()) {
            letterCount.put(c, letterCount.getOrDefault(c, 0) + 1);
        }

        long totalPalindromes = 0;

        // For each letter that appears at least twice
        for (char c : letterCount.keySet()) {
            int count = letterCount.get(c);
            if (count >= 2) {
                // Calculate number of pairs of this letter (for first and last positions)
                long pairs = (long) count * (count - 1) / 2;

                // For each pair, any character can be in the middle
                totalPalindromes += pairs * S.length();
            }
        }
    }

    public class Solution {
        static int countpieces(int length, int stick1, int stick2) {
            return (stick1 / length) + (stick2 / length);
        }

        static boolean canFormSquare(int length, int stick1, int stick2) {
            return countpieces(length, stick1, stick2) >= 4;
        }

        public static int solution(int A, int B) {
            // Start with the maximum possible length and decrease until we find a valid solution
            for (int length = Math.min(A, B); length > 1; length--) {  // Changed from length > 0 to length > 1
                if (canFormSquare(length, A, B)) {
                    return length;
                }
            }
            return 0;
        }
    }

    public class Test {
        static int countPieces(int length, int stick1, int stick2) {
            return stick1 / length + stick2 / length;
        }

        static boolean canFormSquare(int length, int stick1, int stick2) {
            return countPieces(length, stick1, stick2) >= 4;
        }

        public static int solution(int A, int B) {
            //Changed min to max
            for (int length = Math.min(A, B); length > 0; length--) {
                if (canFormSquare(length, A, B)) {
                    return length;
                }
            }
            return 0;
        }
    }

    class Solution {
        public int solution(String S) {
            if (S == null || S.length() < 3) {
                return 0;
            }

            // Count frequencies of each character
            int[] charCount = new int[26];
            for (char c : S.toCharArray()) {
                charCount[c - 'a']++;
            }

            int totalPairs = 0;
            int totalChars = 0;

            for (int count : charCount) {
                totalPairs += count / 2;
                totalChars += count;
            }

            // For each palindrome, we need 3 characters (1 pair + 1 single)
            // Maximum palindromes = floor(total characters / 3)
            int maxByTotal = totalChars / 3;

            // But we also need at least one pair per palindrome
            int maxByPairs = totalPairs;

            return Math.min(maxByTotal, maxByPairs);
        }
    }


    public static int binarySearch(int[] nums, int target) {
        int leftLimit = 0;
        int rightLimit = nums.length - 1;

        while (rightLimit - leftLimit > 1) {
            int midIndex = (int) (rightLimit + leftLimit) / 2;
            int middleNumber = nums[midIndex];
            if (middleNumber == target) {
                return midIndex;
            }
            if (middleNumber < target) {
                leftLimit = midIndex;
            } else {
                rightLimit = midIndex;
            }
        }
        return nums[leftLimit] == target ? leftLimit : nums[rightLimit] == target ? rightLimit : -1;
    }

    public static int searchBinary(int[] nums, int target) {
        int left = 0; // initialize left pointer to 0
        int right = nums.length - 1; // initialize right pointer to the last index of the array

        while (left <= right) { // continue the loop till left pointer is less than or equal to right pointer
            int mid = (right + left) / 2; // calculate the middle index of the array
//            int mid = left + (right - left) / 2; // calculate the middle index of the array

            if (nums[mid] == target) { // check if the middle element is equal to target
                return mid; // return the middle index
            } else if (nums[mid] < target) { // check if the middle element is less than target
                //TEN FRAGMENT SIE ROZNI OD MOJEGO - odrzucanie środka (bo właśnie go sprawdzilismy na górze) poprzez przesuwanie indeksu
                left = mid + 1; // move the left pointer to the right of middle element
            } else { // if the middle element is greater than target
                right = mid - 1; // move the right pointer to the left of middle element
            }
        }
        return -1; // target not found in the array
    }


    public static int binaryGap(int N) {
        // Implement your solution here
        String binaryString = Integer.toBinaryString(N);
        Character lastChar = binaryString.charAt(binaryString.length() - 1);
        ArrayList<String> list = new ArrayList<>(Arrays.asList(binaryString.split("1")));
        if (lastChar == '0') {
            list.remove(list.size() - 1);
        }
        return list.stream().flatMapToInt(s -> IntStream.of(s.length())).max().orElse(0);
    }

    public static int[] cyclicRotation(int[] A, int K) {
        LinkedList<Integer> queue = new LinkedList(IntStream.of(A).boxed().collect(Collectors.toList()));
        for (int i = 0; i < K; i++) {
            Integer pop = queue.pollLast();
            queue.addFirst(pop);
        }
        return queue.stream().mapToInt(i -> i).toArray();
    }

    public int findBiggestPositiveIntegerGap(int[] A) {
        ArrayList<Integer> list = new ArrayList(IntStream.of(A).sorted().filter(i -> i > 0).boxed().collect(Collectors.toList()));

        if (list.size() == 0) return 1;

        int width = 1;
        for (int i = 0; i < list.size() - width; i++) {
            int a = list.get(i);
            int b = list.get(i + width);
            if (b - a > 1) return a + 1;
        }
        return list.get(list.size() - 1) + 1;
    }

    public boolean isPalindrome(ListNode head) {
        ListNode p1 = head;
        ListNode p2;

        LinkedList<ListNode> linkedList = new LinkedList<>();

        linkedList.addFirst(p1);

        while (p1.next != null) {
            p1 = p1.next;
            linkedList.add(p1);
        }

        while (linkedList.size() > 1) {
            p1 = linkedList.pollFirst();
            p2 = linkedList.pollLast();
            if (p1.val != p2.val) return false;
        }
        return true;
    }

    /**
     * 1.Finding the Middle (Fast/Slow Pointers):
     * The fast pointer moves twice as fast as the slow pointer
     * When the fast pointer reaches the end of the list, the slow pointer will be at the middle
     * This is a classic use of the two-pointer technique to find the midpoint of a linked list in O(n/2) time
     * <p>
     * 2.Reversing the Second Half:
     * Uses three pointers (prev, slow, and temp) to reverse the second half in-place
     * This is another application of pointer manipulation to efficiently reverse a linked list
     * <p>
     * 3.Comparing the Halves:
     * Uses two pointers (fast and slow) to simultaneously traverse the first half and reversed second half
     * Compares corresponding values to check for palindrome property
     */
    public boolean isPalindromeTwoPointers(ListNode head) {
        // Initialize two pointers at the head
        // slow will move one step at a time
        // fast will move two steps at a time
        ListNode slow = head, fast = head, prev, temp;

        // Phase 1: Find the middle of the linked list using the two-pointer technique
        // When fast reaches the end, slow will be at the middle
        while (fast != null && fast.next != null) {
            slow = slow.next;      // Move slow one step
            fast = fast.next.next; // Move fast two steps
        }

        // At this point:
        // - If list has odd number of nodes, slow is at the middle node
        // - If list has even number of nodes, slow is at the start of second half

        // Phase 2: Reverse the second half of the linked list
        prev = slow; // Initialize prev pointer to the middle node (or start of second half)
        slow = slow.next; // Move slow to the next node (first node to reverse)
        prev.next = null; // Break the link between first and second half

        // Reverse the second half by changing next pointers
        while (slow != null) {
            temp = slow.next;    // Store the next node in temporary variable
            slow.next = prev;    // Reverse the link to point to previous node - next node is previous node
            prev = slow;         // Move prev to current node - previous node to current node
            slow = temp;         // Move slow to next node (saved in temp) - slow node to next node
        }

        // Phase 3: Compare the first half and reversed second half
        // fast pointer points to the head of first half
        fast = head;
        // slow pointer (now prev) points to the head of reversed second half
        slow = prev;

        // Compare nodes from both halves
        while (slow != null) {
            if (fast.val != slow.val) return false; // Not a palindrome if values don't match
            fast = fast.next;    // Move through first half
            slow = slow.next;    // Move through reversed second half
        }

        // If we've reached here, the list is a palindrome
        return true;
    }

    /**
     * 167. Two Sum II - Input Array Is Sorted
     * https://leetcode.com/problems/two-sum-ii-input-array-is-sorted/description/
     * Array jest posortowany, więc kombinacja ogranicza się do większy/mniejszy - gdy jest za mało/za dużo przy każdej iteracji, to wiadomo w którą strone się poruszać.
     *
     * @param numbers
     * @param target
     * @return
     */
    public int[] twoSum(int[] numbers, int target) {
        int p1 = 0;
        int p2 = numbers.length - 1;

        while (p1 <= p2) {
            int sum = numbers[p1] + numbers[p2];
            if (sum == target) return new int[]{++p1, ++p2};

            if (sum > target) p2--;
            else p1++;
        }
        return new int[]{};
    }

    /**
     * 11. Container With Most Water
     * https://leetcode.com/problems/container-with-most-water/
     * Chodzi o przesuwanie pointera - jeden bok robi ograniczenie pola dla drugiego, wiec ma to sens tylko wtedy, jezeli nowy bok byłby większy, zeby szukac innego wiekszego.
     * Wtedy istnieje szansa na zwiększenie pola
     *
     * @param height
     * @return
     */
    public int maxArea(int[] height) {
        int maxArea = 0;
        int left = 0;
        int right = height.length - 1;

        while (left < right) {
            int area = Math.min(height[left], height[right]) * (right - left);
            if (area > maxArea) maxArea = area;

            if (height[left] < height[right]) left++;
            else right--;
        }
        return maxArea;
    }

    /**
     * 88. Merge sorted array
     * https://leetcode.com/problems/merge-sorted-array/description/
     * Chodzi o to, zeby przesuwac wskazniki od tylu - gdyz tablice sa posortowane i wiemy, ze elementy od +m są zerami
     * - porównując ostatnie niezerowe elementy w obu tablicach, jestemy w stanie stwierdzic ktory element powinien byc z tylu.
     *
     * @param nums1
     * @param m
     * @param nums2
     * @param n
     */
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int p1 = m - 1; //elements in nums1 without 0
        int p2 = n - 1; //elements in nums2
        int k = m + n - 1; //size of nums1 n+m

        while (p2 >= 0) { //while p2 has elemenets that were not inserted
            if (p1 >= 0 && nums1[p1] > nums2[p2]) { //jezeli p1 wskazujacy na ostatni niezerowy element jest wiekszy od p2
                nums1[k--] = nums1[p1--]; //to znaczy, ze bedzie on z tylu (gdyz tablice sa posortowane rosnaco)
            } else {
                nums1[k--] = nums2[p2--]; //jezeli nie, to element z p2 jest wiekszy i musi byc z tylu
            }
        }
    }

    /**
     * 611. Valid Triangle Number
     * https://leetcode.com/problems/valid-triangle-number/description/
     *
     * @param nums
     * @return
     */
    public int triangleNumber(int[] nums) {
        Arrays.sort(nums);

        int n = nums.length;
        int count = 0;

        for (int i = n - 1; i >= 1; i--) {
            int left = 0;
            int right = i - 1;

            while (left < right) {
                if (nums[left] + nums[right] > nums[i]) {
                    count += right - left; //wszystkie na prawo od nums[left] sa wieksze, wiec tez pasuja
                    right--;
                } else {
                    left++;
                }

            }
        }
        return count;
    }

    public List<List<String>> groupAnagrams(String[] strs) {
        List<List<String>> output = new ArrayList<>();
        LinkedList<String> stringLinkedList = new LinkedList<>(Arrays.asList(strs));

        while (!stringLinkedList.isEmpty()) {
            String first = stringLinkedList.pollFirst();
            Iterator<String> iterator = stringLinkedList.iterator();
            List<String> group = new ArrayList<>();
            group.add(first);
            while (iterator.hasNext()) {
                String toCompare = iterator.next();
                if (isAnagram(first, toCompare)) {
                    group.add(toCompare);
                    iterator.remove();
                    if (iterator.hasNext()) iterator.next();
                }
            }
            output.add(group);
        }
        return output;
    }

    public boolean isAnagram(String s, String t) {
        char[] a1 = s.toCharArray();
        char[] a2 = t.toCharArray();

        Arrays.sort(a1);
        Arrays.sort(a2);

        System.out.println("Comparing: " + Arrays.toString(a1) + " and " + Arrays.toString(a2));

        if (a1.length != a2.length) return false;

        int p = a1.length - 1;

        while (p >= 0) {
            if (a1[p] != a2[p]) return false;
            p--;
        }
        return true;
    }
// 2-2
//    public int solution(int[] A) {
//        Arrays.sort(A);
//        int width = 1;
//        int step = 2;
//        for (int i = 0; i < A.length - width; i+=step) {
//            int a = A[i];
//            int b = A[i+width];
//            if(a != b) return a;
//        }
//        return A[A.length-1];
//    }

    public int solution(int K, int M, int[] A) {
        // K - ile ma byc blokow
        // M - nieprzekraczalna wartosc kazdego z elementow
        // returns Minimal large sum z najbardziej optymalnego podzialu


        return 0;
    }

    /**
     * 100. Same tree
     *
     * @param p
     * @param q
     * @return
     */
    public boolean isSameTree(TreeNode p, TreeNode q) {
        if (p == null && q == null) return true;

        if (p == null || q == null || p.val != q.val) return false;

        return isSameTree(p.left, q.left) && isSameTree(p.right, q.right);
    }

    /**
     * 101. Symmetric Tree
     * https://leetcode.com/problems/symmetric-tree/description/?envType=problem-list-v2&envId=breadth-first-search
     *
     * @param root
     * @return
     */
    public boolean isSymmetric(TreeNode root) {
        if (root == null) return true;
        return isMirrorTree(root.left, root.right);
    }

    public boolean isMirrorTree(TreeNode left, TreeNode right) {
        if (left == null && right == null) return true;
        if (left == null || right == null) return false;

        return left.val == right.val && isMirrorTree(left.left, right.right) && isMirrorTree(left.right, right.left);
    }

    /**
     * 104. Maximum Depth of Binary Tree
     * https://leetcode.com/problems/maximum-depth-of-binary-tree/description/?envType=problem-list-v2&envId=breadth-first-search
     *
     * @param root
     * @return
     */
    public int maxDepth(TreeNode root) {
        if (root == null) return 0;
        return 1 + Math.max(maxDepth(root.left), maxDepth(root.right));
    }


    public boolean hasPathSum(TreeNode root, int sum) {
        // iteration method
        if (root == null) {
            return false;
        }
        Stack<TreeNode> path = new Stack<>();
        Stack<Integer> sub = new Stack<>();
        path.push(root);
        sub.push(root.val);
        while (!path.isEmpty()) {
            TreeNode temp = path.pop();
            int tempVal = sub.pop();
            if (temp.left == null && temp.right == null) {
                if (tempVal == sum) return true;
            } else {
                if (temp.left != null) {
                    path.push(temp.left);
                    sub.push(temp.left.val + tempVal);
                }
                if (temp.right != null) {
                    path.push(temp.right);
                    sub.push(temp.right.val + tempVal);
                }
            }
        }
        return false;
    }

    public int removeDuplicates(int[] nums) {
        int left = 0; //left
        for (int right = 1; right < nums.length; right++) {//right
            if (nums[left] != nums[right]) { //if left != right
                left++; //move left
                nums[left] = nums[right]; //assing right to left
            }
        }
        return left + 1;
    }

    /**
     * 217. Contains Duplicate
     * https://leetcode.com/problems/contains-duplicate/description/
     *
     * @param nums
     * @return
     */
    public boolean containsDuplicate(int[] nums) {
//        if(nums.length < 2) return false;
//        for (int left = 0; left < nums.length-1; left++) {
//            for (int right = nums.length-1; right > left; right--) {
//                if(nums[left] == nums[right]) return true;
//            }
//        }
//        return false;
        Set<Integer> set = IntStream.of(nums).boxed().collect(Collectors.toSet());
        System.out.println(set);
        return nums.length != set.size();
    }

    /**
     * 268. Missing Number
     * https://leetcode.com/problems/missing-number/
     *
     * @param nums
     * @return
     */
    public int missingNumber(int[] nums) {
        int sumWhole = IntStream.range(0, nums.length + 1).sum();
        int sumActual = IntStream.of(nums).sum();
        System.out.println(sumWhole);
        System.out.println(sumActual);
        return sumWhole - sumActual;
//        TreeSet<Integer> treeSet = new TreeSet<>(Arrays.stream(nums).boxed().collect(Collectors.toList()));
//        for (int i = 0; i <= treeSet.size(); i++) {
//            if(!treeSet.contains(i)) return i;
//        }
//        return 0;
    }

    /**
     * 448. Find All Numbers Disappeared in an Array
     * https://leetcode.com/problems/find-all-numbers-disappeared-in-an-array/description/
     *
     * @param nums
     * @return
     */
    public List<Integer> findDisappearedNumbers(int[] nums) {
        HashSet<Integer> hashSet = IntStream.of(nums).boxed().collect(Collectors.toCollection(HashSet::new));
        List<Integer> output = new LinkedList<>();

        IntStream.range(1, nums.length + 1).forEach(i -> {
                    if (!hashSet.contains(i)) output.add(i);
                }
        );
        return output;
    }

    /**
     * 1365. How Many Numbers Are Smaller Than the Current Number
     * https://leetcode.com/problems/how-many-numbers-are-smaller-than-the-current-number/description/
     * robisz hashmape indeksow - jezeli istnieje juz, to ignorujesz
     *
     * @param nums
     * @return
     */
    public int[] smallerNumbersThanCurrent(int[] nums) {
        int[] copy = Arrays.copyOf(nums, nums.length);
        Arrays.sort(copy);
        HashMap<Integer, Integer> countMap = new HashMap<>();
        b
        for (int i = 0; i < copy.length; i++) {
            if (!countMap.containsKey(copy[i])) {
                countMap.put(copy[i], i);
            }
        }
        int[] output = new int[nums.length];
        for (int i = 0; i < nums.length; i++) {
            output[i] = countMap.get(nums[i]);
        }
        return output;
    }

    /**
     * 1266. Minimum Time Visiting All Points
     * https://leetcode.com/problems/minimum-time-visiting-all-points/description/
     * Maksymalny ruch jest liniowy po skosie, ktory najbardziej optymalizuje czas. Znajdujesz najwieksza liczbe ruchow po skosie, a potem ruchy poziome/pionowe.
     *
     * @param points
     * @return
     */
    public int minTimeToVisitAllPoints(int[][] points) {
        int width = 1;
        int sum = 0;
        for (int i = 0; i < points.length - width; i++) {
            int[] a = points[i];
            int[] b = points[i + width];

            int deltaX = Math.abs(a[0] - b[0]);
            int deltaY = Math.abs(a[1] - b[1]);

            if (deltaX == deltaY) {
                sum += deltaX;
            } else if (deltaX < deltaY) {
                sum += deltaX + Math.abs(deltaY - deltaX);
            } else {
                System.out.println("im here:");
                sum += deltaY + Math.abs(deltaX - deltaY);
            }
        }
        return sum;
    }

    /**
     * 1. Two sum
     *
     * @param nums
     * @param target
     * @return
     */
    public int[] twoSum1(int[] nums, int target) {
        HashMap<Integer, Integer> hashMap = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            int diff = target - nums[i];
            if (hashMap.containsKey(diff)) return new int[]{i, hashMap.get(diff)};
            else hashMap.put(nums[i], i);
        }
        return new int[]{};
    }

    /**
     * 20. Valid Parentheses
     */
    public boolean isValid(String s) {
        HashMap<Character, Character> map = new HashMap<>();
        map.put('{', '}');
        map.put('[', ']');
        map.put('(', ')');
        Stack<Character> stack = new Stack<>();

        for (char c : s.toCharArray()) {
            if (map.containsKey(c)) {
                stack.push(c);
            } else if (map.containsValue(c) && !stack.isEmpty()) {
                Character firstOut = stack.pop();
                if (c != map.get(firstOut)) return false;
            } else {
                return false;
            }
        }
        if (stack.isEmpty()) return true;
        return false;
    }

    /**
        musze sprawdzic w n, czy n+1 jest val
        jezeli jest val, to podmienic referencje do nexta
     */
    public ListNode removeElements(ListNode head, int val) {
//        if (head == null || head.next == null) return null;
//        if (head.val == val) {
//            head.val = head.next.val;
//        }
//        if (head.next.val == val) {
//           head.next = head.next.next;
//           removeElements(head.next, val);
//        }
//        return head;
        if(head == null) return null;
        ListNode next = removeElements(head.next, val);
        if(head.val == val) return next;
        head.next = next;
        return head;

    }
}