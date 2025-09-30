import java.util.*;

import supportclass.ListNode;
import supportclass.TreeNode;

public class Grind75 {

    /**
     * 1. Two sum https://leetcode.com/problems/two-sum/
     * @param nums array of integers
     * @param target
     * @return indicies of array that sums to target
     * skracamy poszukiwanie z lewej strony, skanujemy do prawej
     */
    public int[] twoSum(int[] nums, int target) {
        int n = nums.length;
        for(int i = 0; i < n; i++) {
            for(int j = i+1; j<n; i++) {
                int sum = nums[i] + nums[j];
                if (sum == target) return new int[]{i, j};
            }
        }
        return new int[]{};
    }

    /**
     * 20. Valid Parentheses https://leetcode.com/problems/valid-parentheses/
     * @param s
     * @return
     * zrobic to na stacku
     */
    public boolean isValid(String s) {
        var mapping = new HashMap<Character, Character>();
        mapping.put('(', ')');
        mapping.put('[', ']');
        mapping.put('{', '}');
        var stack = new Stack<Character>();
        for (char c : s.toCharArray()) {
            if (mapping.containsKey(c)) {
                stack.push(c);
            } else {
                if (stack.isEmpty()) return false;
                char check = stack.pop();
                if (mapping.get(check).equals(c)) {
                    continue;
                } else return false;
            }
        }
        return stack.isEmpty();
    }

    /**
     * 21. Merge Two Sorted Lists - https://leetcode.com/problems/merge-two-sorted-lists/description/
     * @param list1
     * @param list2
     * @return
     */
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        var comparator = new Comparator<ListNode>() {
            @Override
            public int compare(ListNode o1, ListNode o2) {
                if (o1.val > o2.val) return 1;
                if (o1.val == o2.val) return 0;
                else return -1;
            }

            @Override
            public boolean equals(Object obj) {
                return false;
            }
        };
        var collection = new ArrayList<ListNode>();
        while(list1 != null) {
            collection.add(list1);
            list1 = list1.next;
        }
        while(list2 != null) {
            collection.add(list2);
            list2 = list2.next;
        }
        collection.sort(comparator);
        System.out.println(collection);

        for (int i = 0; i < collection.size()-1; i++) {
            collection.get(i).next = collection.get(i+1);
        }
        return collection.isEmpty() ? null : collection.get(0);
    }

    /**
     * 121. Best Time to Buy and Sell Stock - https://leetcode.com/problems/best-time-to-buy-and-sell-stock/description/
     * @param prices
     * @return
     * i j - jezeli i > j zapamietaj dolek, czyli najmniejsza z aktualnego i oraz poprzedniego low
     * jezeli i < j sprawdz roznice - jezeli wieksza od poprzedniej, zapisz
     */
    public int maxProfit(int[] prices) {
        int low = prices[0];
        int maxProfit = 0;
        int width = 1;
        for (int i = 0; i <  prices.length - width; i++) {
            int j = i + width;
            if (prices[i] > prices[j]) {
                low = Math.min(prices[j], low);
            } else {
                int diff = prices[j] - low;
                if (maxProfit <= diff) {
                    maxProfit = diff;
                }
            }
        }
        return maxProfit;
    }

    /**
     * 125. Valid Palindrome - https://leetcode.com/problems/valid-palindrome/description/
     * @param s
     * @return
     */
    public boolean isPalindrome(String s) {
        s = s.toLowerCase();
        int[] arrayOfChars = s.chars().filter( v -> (v >= '0' && v <='9') || (v >= 'a' && v <='z') ).toArray();
        if (arrayOfChars.length == 0) return true;
        int p1 = 0;
        int p2 = arrayOfChars.length-1;
        while(p1 < p2) {
            if (arrayOfChars[p1] != arrayOfChars[p2]) return false;
            p1++;
            p2--;
        }
        return true;
    }

    /**
     * 226. Invert Binary Tree - https://leetcode.com/problems/invert-binary-tree
     * @param root
     * @return
     * Algorytm schodzi w głąb (Depth-first search) - najpierw schodzi w lewo az do samego konca, dopiero po odwroceniu lewego zacznie robic prawe
     * DFS - rekurencje, stos
     * BFS - kolejka (FIFO)
     */
    public TreeNode invertTree(TreeNode root) {
        if(root == null) return root;
        TreeNode swap = root.left;
        root.left = root.right;
        root.right = swap;
        invertTree(root.left);
        invertTree(root.right);
        return root;
    }

    /**
     * 242. Valid Anagram - https://leetcode.com/problems/valid-anagram/description/
     * @param s
     * @param t
     * @return
     */
    public boolean isAnagram(String s, String t) {
        if(s.isEmpty() || t.isEmpty()) return false;
        if(s.length() != t.length()) return false;
        char[] sa = s.toCharArray();
        char[] ta = t.toCharArray();
        Arrays.sort(sa);
        Arrays.sort(ta);
        for (int i = 0; i < sa.length; i++) {
            if (sa[i] != ta[i]) return false;
        }
        return true;
    }

    /**
     * 704. Binary Search - https://leetcode.com/problems/binary-search/description/
     * @param nums
     * @param target
     * @return
     * zapomnialem, ze jezeli srodek juz sprawdzilem, to granice tez powinienem +1 albo -1. dodatkowo obliczanie srodka powinno byc o przesuniecie od lewej (bezwzglednie)
     */
    public int search(int[] nums, int target) {
        if (nums.length == 1) {
            if (nums[0] == target) return 0;
        }
        int left = 0;
        int right = nums.length-1;

        while (left < right) {
            int midIndex = left + (right-left)/2;
            int midVal = nums[midIndex];
            if (midVal == target) return midIndex;
            if (midVal > target) {
                right = midIndex - 1;
            } else {
                left = midIndex + 1;
            }
        }
        return -1;
    }

    /**
     * 733. Flood Fill - https://leetcode.com/problems/flood-fill/description/
     * @param image
     * @param sr
     * @param sc
     * @param color
     * @return
     * Mialem problem z rozroznieniem warunku wiersz/kolumn w sprawdzeniu czy dodawac nowy koord do kolejki
     * Musialem dodac rowniez if (originalColor == color) return image; - zeby algorytm sie skonczyl i nie zapetlal w nieskonczonosc
     */
    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        int[][] directions = {
                {-1,0},
                {1,0},
                {0,-1},
                {0,1}
        };
        int originalColor = image[sr][sc];
        image[sr][sc] = color;

        if (originalColor == color) return image;
        Queue<int[]> coordsQueue = new LinkedList<>();
        coordsQueue.add(new int[]{sr, sc});

        while (!coordsQueue.isEmpty()) {
            int[] point = coordsQueue.poll();
            for (int[] direction : directions) {
                int r = point[0] + direction[0];
                int c = point[1] + direction[1];
                if (r >= 0 && r < image.length && c >= 0 && c < image[0].length) {
                    System.out.println(r + " " + c);
                    if (image[r][c] == originalColor) {
                        coordsQueue.add(new int[]{r, c});
                        image[r][c] = color;
                    }
                }
            }
        }
        return image;
    }

    /**
     * 235. Lowest Common Ancestor of a Binary Search Tree - https://leetcode.com/problems/lowest-common-ancestor-of-a-binary-search-tree/description/
     * @param root
     * @param p
     * @param q
     * @return
     * Binary-search tree - po lewej mniejsze od node, po prawej wieksze od node
     * mialem problem ze zrozumieniem BST
     * potem warunek, ze jezeli oba sa mniejsze to po lewej musi byc, jezeli oba sa wieksze to po prawej, jezeli rozne lub rowne to musi byc wspolny ancestor
     * tez przy wejsciu do rekurencji nie dodawalem return
     */
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        if(root == null) return root;
        if (p.val < root.val && q.val < root.val) {
            return lowestCommonAncestor(root.left, p, q);
        } else if (p.val > root.val && q.val > root.val) {
            return lowestCommonAncestor(root.right, p, q);
        } else {
            // p lub q jest root albo po różnych stronach
            return root;
        }
    }

    /**
     * 110. Balanced Binary Tree - https://leetcode.com/problems/balanced-binary-tree/description/
     * @param root
     * @return
     * chodzi tu o inkrementacje wartosci w kazdej iteracji. jezeli glebokosci sa wieksze niz 1 to nie jest balanced
     */
    boolean ans = true;
    public boolean isBalanced(TreeNode root) {
        compareDepth(root);
        return ans;
    }
    public int compareDepth(TreeNode root) {
        if (root == null) return 0;
        int left = compareDepth(root.left);
        int right = compareDepth(root.right);
        if (Math.abs(left-right) > 1)
            ans = false;
        return 1 + Math.max(left, right);
    }

    /**
     * 141. Linked List Cycle - https://leetcode.com/problems/linked-list-cycle/
     * @param head
     * @return
     */
    public boolean hasCycle(ListNode head) {
        Set<ListNode> set = new HashSet<>();
        boolean hasCycle = false;
        ListNode f = head;
        while (f != null) {
            if (!set.contains(f)) {
                set.add(f);
                f = f.next;
            } else {
                hasCycle = true;
                break;
            }
        }
        return hasCycle;
    }
    //POPRAWNE ROZWIĄZANIE POWINNO BYĆ TAKIE, ŻE W KOŃCU DWA POINTERY SPOTKAJĄ SIĘ I BĘDĄ RÓWNE - JEŻELI TAK, TO JEST CYKL
//    public boolean hasCycle(ListNode head) {
//        ListNode slow = head, fast = head;
//
//        while (fast != null && fast.next != null) {
//            slow = slow.next;
//            fast = fast.next.next;
//
//            if (slow == fast)
//                return true;
//        }
//
//        return false;
//    }

    /** 232. Implement Queue using Stacks - https://leetcode.com/problems/implement-queue-using-stacks/description/
     *
     */
    class MyQueue {

        private Stack<Integer> firstStack = new Stack<>();
        private Stack<Integer> secondStack = new Stack<>();

        public MyQueue() {

        }

        public void push(int x) {

        }

        public int pop() {

        }

        public int peek() {

        }

        public boolean empty() {

        }
    }

    /**
     * https://leetcode.com/problems/first-bad-version/description/
     * [good good good bad bad]
     * [good good bad]
     * @param n
     * @return
     */
    public int firstBadVersion(int n) {
        int left = 1;
        int right = n;

        while(left < right) {
            int mid = left + (right-left)/2;
            if (isBadVersion(mid)) {
                right = mid;
            } else {
                left = mid + 1;
            }
        }
        return left;
    }
    public boolean isBadVersion(int version) {
        return false;
    }

    /**
     * 383. Ransom Note - https://leetcode.com/problems/ransom-note/
     * @param ransomNote
     * @param magazine
     * @return
     */
    public boolean canConstruct(String ransomNote, String magazine) {
        char[] arrayOfMagazineLetters = magazine.toCharArray();
        var lettersMap = new HashMap<Character, Integer>();
        for (char c : arrayOfMagazineLetters) {
            if (!lettersMap.containsKey(c)) {
                lettersMap.put(c, 1);
            } else {
                lettersMap.put(c, lettersMap.get(c) + 1);
            }
        }
        char[] charsOfRansomNote = ransomNote.toCharArray();
        for (char c : charsOfRansomNote) {
            if (!lettersMap.containsKey(c)) {
                return false;
            }
            else {
                int amount = lettersMap.get(c);
                if (amount <= 0) {
                    return false;
                }
                lettersMap.put(c, amount - 1);
            }
        }
        return true;
    }
//    public boolean canConstruct(String ransomNote, String magazine) {
//        if (ransomNote.length() > magazine.length()) return false;
//        int[] alphabets_counter = new int[26];
//
//        for (char c : magazine.toCharArray())
//            alphabets_counter[c-'a']++;
//
//        for (char c : ransomNote.toCharArray()){
//            if (alphabets_counter[c-'a'] == 0) return false;
//            alphabets_counter[c-'a']--;
//        }
//        return true;
//    }

    public ListNode middleNode(ListNode head) {
        ListNode slow = head;
        ListNode fast = head;

        while (fast != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow;
    }


    public boolean isPalindrome(ListNode head) {
        ListNode slow = head;
        ListNode fast = head;

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        ListNode secondHalf = reverse(slow);
        slow.next = null;
        while (secondHalf != null && head != null) {
            if (secondHalf.val != head.val) return false;
            secondHalf = secondHalf.next;
            head = head.next;
        }
        return true;
    }

    /**
     * Algorytm:
     * 1. Znajdź środek listy za pomocą slow/fast pointers.
     * 2. Odwróć drugą połowę listy in-place (zmieniając wskaźniki .next).
     * Palindrome Linked List – dwa warianty odwracania:
     *
     * Wariant A: od slow (środek należy do 2. połowy)
     *
     *  [1] -> [2] -> [3] -> [2] -> [1] -> null
     *                ↑
     *               slow
     *
     *  Po odwróceniu:
     *  [1] -> [2]      [1] -> [2] -> [3] -> null
     *
     * Wariant B: od slow.next (środek należy do 1. połowy)
     *
     *  [1] -> [2] -> [3] -> [2] -> [1] -> null
     *                ↑
     *               slow
     *
     *  Po odwróceniu:
     *  [1] -> [2] -> [3]      [1] -> [2] -> null
     *
     *  Wariant B jest popularniejszy, bo środkowy element (przy nieparzystej długości)
     * zostaje naturalnie pominięty w porównaniach.
     *
     * Następnie porównujemy elementy z pierwszej połowy (head) i z prev
     * aż do końca odwróconej połowy.
     *
     * WAŻNE!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!
     * jezeli po wykonaniu algorytmu nie zrobimy slow.next = null, to pierwsza lista dalej posiada referencje do drugiej.
     * czyli:
     * head: 1 -> 2 -> 3 -> 2 -> null
     * prev (odwrócona druga połowa): 1 -> 2 -> null
     */
    private ListNode reverse(ListNode head) {
        ListNode prev = null;
        ListNode curr = head;
        ListNode next;

        while (curr != null) {
            //PART 1 - zamien
            next = curr.next; // zapamietaj nastepny
            curr.next = prev; // odwróć wskaźnik

            //PART 2 - przygotuj nastepne
            prev = curr; // przesuń prev
            curr = next; // przesuń current
        }
        return prev;
    }

    public String longestCommonPrefix(String[] strs) {
        String prefix = strs[0];
        for (int i = 0; i < strs.length - 1; i++) {
            String s1 = strs[i];
            String s2 = strs[i+1];

            String common = "";
            for (int j = 1; j <= Math.min(s1.length(), s2.length()); j++) {
                String sub1 = s1.substring(0, j);
                String sub2 = s2.substring(0, j);

                if (sub1.equals(sub2)) {
                    common = sub1;
                }
            }
            prefix = common.length() < prefix.length() ? common : prefix;
        }
        return prefix;
    }

    int maxDiameter = 0; // zmienna globalna do przechowywania największej średnicy
    public int diameterOfBinaryTree(TreeNode root) {
        countDepth(root);
        return maxDiameter;
    }

    // Funkcja DFS, która liczy głębokość węzła
    public int countDepth(TreeNode node) {
        if (node == null) return 0;
        int left = countDepth(node.left);
        int right = countDepth(node.right);

        maxDiameter = Math.max(maxDiameter, left + right);
        return Math.max(left, right) + 1;
    }

    public int maxDepth(TreeNode root) {
        if(root == null) return 0;
        return Math.max(maxDepth(root.left), maxDepth(root.right)) +1;
    }

    public boolean isSameTree(TreeNode p, TreeNode q) {
        Queue<TreeNode> que1 = new LinkedList<>();
        Queue<TreeNode> que2 = new LinkedList<>();

        if (p == null && q == null) return true;
        que1.add(p);
        que2.add(q);
        while(!que1.isEmpty() || !que2.isEmpty()) {
            TreeNode pop1 = que1.poll();
            TreeNode pop2 = que2.poll();
            if (pop1 == null || pop2 == null) return false;
            if ((pop1.val != pop2.val)) return false;
            if (pop1.left != null || pop2.left != null) {
                que1.add(pop1.left);
                que2.add(pop2.left);
            }
            if (pop1.right != null || pop2.right != null) {
                que1.add(pop1.right);
                que2.add(pop2.right);
            }
        }
        return true;
    }
    public boolean isSameTree(TreeNode p, TreeNode q) {
        if (p == null && q == null) return true;          // oba null → OK
        if (p == null || q == null) return false;         // jedno null → NIE
        if (p.val != q.val) return false;                 // różne wartości → NIE

        // sprawdzamy lewego i prawego rekurencyjnie
        return isSameTree(p.left, q.left) && isSameTree(p.right, q.right);
    }


    // dla kazdego wezla musze sprawdzic, czy lewy.prawy == prawy.lewy && lewy.lewy == prawy.prawy
    public boolean isSymmetric(TreeNode root) {
        if (root == null) return true;
        return checkSymmetryOnLevel(root.left, root.right);
    }

    private boolean checkSymmetryOnLevel(TreeNode left, TreeNode right) {
        if (right == null && left == null) return true;
        if (right == null || left == null) return false;
        if (left.val != right.val) return false;
        return checkSymmetryOnLevel(left.right, right.left) && checkSymmetryOnLevel(left.left, right.right);
    }

    public boolean isSubtree(TreeNode root, TreeNode subRoot) {
        if (subRoot == null) return true;
        if (root == null) return false;
        // UWAGA: tutaj nie kończymy od razu, tylko sprawdzamy wszystkie opcje
        // jezeli zostawilbym taki kod, to sprawdzam tylko jeden węzeł (pierwszy znaleziony) a nie wszystkie możliwe
//        if (root.val == subRoot.val) {
//            return checkTrees(root, subRoot);
//        }
        if (checkTrees(root, subRoot)) {
            return true;
        }
        return isSubtree(root.left, subRoot) || isSubtree(root.right, subRoot);
    }
    private boolean checkTrees(TreeNode root, TreeNode subRoot) {
        if (root == null && subRoot == null) return true;
        if (root == null || subRoot == null) return false;
        if (root.val != subRoot.val) return false;
        return checkTrees(root.left, subRoot.left) && checkTrees(root.right, subRoot.right);
    }


    public boolean isPalindrome(int x) {
        String number = String.valueOf(x);
        int left = 0;
        int right = number.length()-1;

        while(left < right) {
            if(number.charAt(left) != number.charAt(right)) return false;
            left++;
            right--;
        }
        return true;
    }

    private Random random = new Random();
    private int[] runningSums;
    int totalSum = 0;


    public Solution(int[] w) { //w = [1,3,7]
        runningSums = new int[w.length];
        for (int i = 0; i < w.length; i++) {
            totalSum += w[i]; //11
            runningSums[i] = totalSum; //[1,4,11]
        }
    }

    public int pickIndex() {
        if(this.totalSum == 0) return -1;

        int target = random.nextInt(totalSum) + 1; //3

        int left = 0;
        int right = runningSums.length-1;

        while (left < right) {  //jezeli zostawilbym left <= right to nigdy nie przeskoczylbym warunku

            int mid = left + (right - left)/2; //i=1    i=1

            if (runningSums[mid] == target) return mid; //nie   nie
            if (runningSums[mid] < target) { //nie jest    nie jest
                left = mid + 1; //x     [4], left==right            ZWRACAMY WYZSZY INDEKS DLA PROBABILITY przez zastosowanie running sum.
            } else {
                right = mid; //[1,4]   x
            }
        }
        return left; //zwracam indeks w[1] na podstawie running sum. przez to ze nie ma left <= right, zawsze na koncu jest left=right.
    }



    public List<Integer> spiralOrder(int[][] matrix) {
        int topRow = 0;
        int rightCol = matrix[0].length-1;
        int bottomRow = matrix.length-1;
        int leftCol = 0;
        LinkedList<Integer> queue = new LinkedList<>();

        while (topRow <= bottomRow && leftCol <= rightCol) {
            for (int i = topRow; i <= rightCol; i++) {
                queue.add(matrix[topRow][i]);
            }
            topRow++;

            for (int i = topRow; i <= bottomRow; i++) {
                queue.add(matrix[i][rightCol]);
            }
            rightCol--;


            if (topRow <= bottomRow) {
                for (int i = rightCol; i >= leftCol; i--) {
                    queue.add(matrix[bottomRow][i]);
                }
                bottomRow--;
            }

            if (leftCol <= rightCol) {
                for (int i = bottomRow; i >= topRow; i--) {
                    queue.add(matrix[i][leftCol]);
                }
                leftCol++;
            }
        }
        return queue;
    }

    public void setZeroes(int[][] matrix) {

        boolean firstRow = false;
        boolean firstCol = false;

        //marks
        for(int i = 0; i < matrix.length; i++) {
            for(int j = 0; j < matrix[0].length; j++) {
                if(matrix[i][j] == 0) {
                   if(j == 0) firstCol = true;
                   if(i == 0) firstRow = true;
                   matrix[0][j] = 0;
                   matrix[i][0] = 0;
                }
            }
        }

//        for (int i = 1; i < matrix.length; i++) {
//            for (int j = 1; j < matrix[i].length; j++) {
//                if(matrix[i][0] == 0 || matrix[0][j] == 0) {
//                    matrix[i][j] = 0;
//                }
//            }
//        }

        //fill rows expect 0
        for(int i = 1; i < matrix.length; i++) {
            if(matrix[i][0] == 0) {
                for (int j = 1; j < matrix[i].length; j++) {
                    matrix[i][j] = 0;
                }
            }
        }

        //fill columns expect 0
        for(int i = 1; i < matrix[0].length; i++) {
            if(matrix[0][i] == 0) {
                for(int j = 1; j < matrix.length; j++) {
                    matrix[j][i] = 0;
                }
            }
        }

        //fill 0 column
        if(firstCol) {
            for(int i = 0; i < matrix.length; i++) {
                matrix[i][0] = 0;
            }
        }

        //fill 0 row
        if (firstRow) {
            for (int i = 0; i < matrix[0].length; i++) {
                matrix[0][i] = 0;
            }
        }
    }
}
