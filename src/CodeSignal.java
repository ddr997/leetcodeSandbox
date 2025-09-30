import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class CodeSignal {

    public static int[][] solution(int[][] heightMap, int startRow, int startCol) {
        Queue<int[]> points = new LinkedList<>();
        int t = 0;
        int[][] directions = {
                {1, 0},
                {-1, 0},
                {0, 1},
                {0, -1}
        };
        int[][] fillMatrix = create2DArrayClone(heightMap);

        points.add(new int[]{startRow, startCol});
        fillMatrix[startRow][startCol] = t;

        while (!points.isEmpty()) {
            int[] point = points.poll();
            int pointValue = heightMap[point[0]][point[1]];
            for (int[] direction : directions) {

                int neighbourPointRow = point[0] + direction[0];
                int neighbourPointCol = point[1] + direction[1];

                if (neighbourPointRow >= 0 && neighbourPointRow < heightMap.length
                        && neighbourPointCol >= 0 && neighbourPointCol < heightMap[0].length) {
                    int neighbourValue = heightMap[neighbourPointRow][neighbourPointCol];
                    if (neighbourValue <= pointValue && neighbourValue == -1) { // tutaj brakowało mi warunku żeby nie dodawać równych wartości cały czas.
                        fillMatrix[neighbourPointRow][neighbourPointCol] = t;
                        points.add(new int[]{neighbourPointRow, neighbourPointCol});
                    }
                }
            }
            t++;
        }
        return fillMatrix;
    }

    private static int[][] create2DArrayClone(int[][] heightMap) {
        int rows = heightMap.length;
        int columns = heightMap[0].length;

        int[][] output = new int[rows][columns];
        for (int i = 0; i < rows ; i++) {
            Arrays.fill(output[i], -1);
        }
        return output;
    }



    public static int[][] solution2(int[][] heightMap, int startRow, int startCol) {
        int rows = heightMap.length;
        int cols = heightMap[0].length;
        int[][] result = create2DArrayClone(heightMap);

        int[][] directions = {{1,0}, {-1,0}, {0,1}, {0,-1}};
        Queue<int[]> queue = new LinkedList<>();
        queue.add(new int[]{startRow, startCol, 0}); // row, col, time
        result[startRow][startCol] = 0;

        while (!queue.isEmpty()) {
            int[] cur = queue.poll();
            int r = cur[0];
            int c = cur[1];
            int t = cur[2];
            int h = heightMap[r][c];

            for (int[] d : directions) {
                int nr = r + d[0];
                int nc = c + d[1];
                if (nr >= 0 && nr < rows && nc >= 0 && nc < cols) {
                    int nh = heightMap[nr][nc];
                    if (nh <= h && result[nr][nc] == -1) {
                        result[nr][nc] = t + 1;
                        queue.add(new int[]{nr, nc, t + 1});
                    }
                }
            }
        }
        return result;
    }

    /**
     * Zwraca liczbę magicznych par w tablicy liczb.
     * Dwie liczby tworzą parę magiczną, jeśli mają taką samą liczbę cyfr
     * i można przekształcić jedną w drugą poprzez zamianę dokładnie dwóch cyfr.
     *
     * @param numbers tablica liczb całkowitych do sprawdzenia
     * @return liczba magicznych par
     */
    public static int countMagicPairs(int[] numbers) {
        List<char[]> arrayOfNumbers = IntStream.of(numbers).boxed().map(String::valueOf).map(String::toCharArray).toList();
        HashMap<Integer, List<char[]>> lengthToNumbersMap = new HashMap<>();
        int magicNumbers = 0;

        for (char[] number : arrayOfNumbers) {
            int length = number.length;

            if (lengthToNumbersMap.containsKey(length)) {
                lengthToNumbersMap.get(length).add(number);
            } else {
                lengthToNumbersMap.put(length, Arrays.asList(number));
            }
        }

        Set<Integer> lengths = lengthToNumbersMap.keySet();
        for (int l : lengths) {
            if (l >= 2) {
                List<char[]> nums = lengthToNumbersMap.get(l);
                if (nums.size() > 2) {
                    int current = 0;
                    while (current <= nums.size()) {
                        char[] i = nums.get(current);
                        for (int j = current+1; j < nums.size(); j++) {
                            int dPairs = 0;
                            char[] jNumber = nums.get(j);
                            for (int k = 0; k< i.length; k++) {
                                char a = i[k];
                                char b = jNumber[k];
                                if (a != b) {
                                   dPairs++;
                                }
                            }
                            if (dPairs == 2) {
                                magicNumbers++;
                            }
                        }
                        current++;
                    }
                }
            }
        }
        return magicNumbers;
    }


    public static int countMagicPairs(int[] numbers) {
        List<char[]> arrayOfNumbers = IntStream.of(numbers)
                .boxed()
                .map(String::valueOf)
                .map(String::toCharArray)
                .toList();

        HashMap<Integer, List<char[]>> lengthToNumbersMap = new HashMap<>();
        int magicNumbers = 0;

        // grupowanie po długości
        for (char[] number : arrayOfNumbers) {
            int length = number.length;
            // 🔧 POPRAWKA: zamiast Arrays.asList(number) -> używam ArrayList i computeIfAbsent
            lengthToNumbersMap
                    .computeIfAbsent(length, k -> new ArrayList<>())
                    .add(number);
        }

        // sprawdzanie par w grupach
        for (int l : lengthToNumbersMap.keySet()) {
            if (l >= 2) {
                List<char[]> nums = lengthToNumbersMap.get(l);

                // 🔧 POPRAWKA: warunek while (current <= nums.size()) -> for (current < nums.size())
                for (int current = 0; current < nums.size(); current++) {
                    char[] i = nums.get(current);
                    for (int j = current + 1; j < nums.size(); j++) {
                        int dPairs = 0;
                        char[] jNumber = nums.get(j);
                        for (int k = 0; k < i.length; k++) {
                            if (i[k] != jNumber[k]) {
                                dPairs++;
                            }
                        }
                        // 🔧 POPRAWKA: wcześniej było tylko (dPairs == 2), teraz także (dPairs == 0)
                        if (dPairs == 0 || dPairs == 2) {
                            magicNumbers++;
                        }
                    }
                }
            }
        }
        return magicNumbers;
    }
}
