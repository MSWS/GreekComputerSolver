import java.util.Arrays;

public class Main {
  private static Disc[] discs = new Disc[5];
  private static final int COLUMNS = 12;

  public static void main(String[] args) {
    discs[4] = new Disc(new int[][]{{3, 4, 12, 2, 5, 10, 7, 16, 8, 7, 8, 8},
                                    {4, 6, 6, 3, 3, 14, 14, 21, 21, 9, 9, 4},
                                    {5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 4},
                                    {11, 14, 11, 14, 11, 14, 14, 11, 14, 11, 14, 11}});

    discs[3] = new Disc(new int[][]{{1, 0, 9, 0, 12, 0, 6, 0, 10, 0, 10, 0},
                                    {3, 26, 6, 0, 2, 13, 9, 0, 17, 19, 3, 12},
                                    {9, 20, 12, 3, 6, 0, 14, 12, 3, 8, 9, 0},
                                    {7, 0, 9, 0, 7, 14, 11, 0, 8, 0, 16, 2,}});

    discs[2] = new Disc(new int[][]{new int[COLUMNS],
                                    {9, 0, 5, 0, 10, 0, 8, 0, 22, 0, 16, 0},
                                    {12, 0, 21, 6, 15, 4, 9, 18, 11, 26, 14, 1},
                                    {7, 8, 9, 13, 9, 7, 13, 21, 17, 4, 5, 0}});

    discs[1] = new Disc(new int[][]{
      new int[COLUMNS], new int[COLUMNS],
      {4, 0, 7, 15, 0, 0, 14, 0, 9, 0, 12, 0},
      {7, 3, 0, 6, 0, 11, 11, 6, 11, 0, 6, 17}
    });

    discs[0] = new Disc(new int[][]{
      new int[COLUMNS], new int[COLUMNS], new int[COLUMNS],
      {7, 0, 15, 0, 8, 0, 3, 0, 6, 0, 10, 0}
    });

    var puzzle = new Puzzle(discs);
    var max = Math.pow(COLUMNS, discs.length);

    for (var target = 20; target < 80; target++) {
      var solutions = 0;
      for (var index = 0; index < max; index++) {
        var offsets = getOffset(index, COLUMNS, discs.length);
        puzzle.setOffsets(offsets);

        if (puzzle.isValid(target)) {
          System.out.printf("Found valid puzzle solution! Offsets: %s\n", Arrays.toString(offsets));
          System.out.printf("Line up: %s\n", Arrays.toString(puzzle.getSingleColumn(0)));
          System.out.printf("Line up: %s\n", Arrays.toString(puzzle.getSingleColumn(1)));
          solutions++;
        }
      }
      System.out.printf("%d has %d solution(s)\n", target, solutions);
    }
  }

  private static int[] getOffset(long index, int base, int discs) {
    if (index > Math.pow(base, discs))
      throw new IndexOutOfBoundsException(index);
    var offsets = new int[discs];
    var d = 0;

    while (index > 0) {
      var remainder = Math.floorMod(index, base);
      offsets[d++] = remainder;

      var quotient = (int) Math.floor(index / (double) base);

      index = quotient;
    }

    return offsets;
  }
}