import java.util.Arrays;

public class Puzzle {
  private final Disc[] discs;
  private final int columns, rows;
  private int[] offsets;

  public Puzzle(Disc[] discs) {
    this.discs = discs;
    columns = discs[0].data()[0].length;
    rows = Arrays.stream(discs).mapToInt(d -> d.data().length).max().orElseThrow();

    System.out.printf("Initialized puzzle with %d columns, %d rows\n", columns, rows);

    if (Arrays.stream(discs).anyMatch(d -> Arrays.stream(d.data()).anyMatch(m -> m.length != columns)))
      throw new IllegalArgumentException("Not all discs have " + columns + " columns");

    offsets = new int[discs.length];
  }

  public void setOffset(int disc, int offset) {
    if (offset >= columns)
      System.out.printf("Set unnecessarily high offset (%d), modulating to %d.\n", offset, offset % columns);

    offsets[disc] = offset % columns;
  }

  public void setOffsets(int[] offsets) {
    if (offsets.length != this.offsets.length)
      throw new IllegalArgumentException("Given offsets length does not match original length");
    this.offsets = offsets;
  }

  public int getOffset(int disc) {
    return offsets[disc];
  }

  private int getValue(int row, int column) {
    for (var d = 0; d < discs.length; d++) {
      var disc = discs[d];
      if (disc.data().length < row) continue;
      var val = disc.data()[row][(column + offsets[d]) % columns];
      if (val == 0) continue;
      return val;
    }

    throw new IllegalArgumentException("Attempted to fetch an un-set row-column value");
  }

  public Disc[] getDiscs() {
    return discs;
  }

  public boolean isValid(int value) {
    for (var col = 0; col < columns; col++) {
      var total = 0;
      for (var row = 0; row < rows; row++) {
        total += getValue(row, col);
        if (total > value)
          return false;
      }

      if (total != value)
        return false;
    }

    return true;
  }

  public boolean isValid() {
    return isValid(42);
  }

  public int[] getSingleColumn(int col) {
    int[] result = new int[rows];
    for (var row = 0; row < rows; row++) {
      result[row] = getValue(row, col);
    }

    return result;
  }
}
