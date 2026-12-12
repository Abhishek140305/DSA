class Solution {
  public int bestTeamScore(int[] scores, int[] ages) {
    int size = scores.length;

    // Pair each player as {score, age}
    int[][] pairs = new int[size][2];
    for (int i = 0; i < size; i++) {
      pairs[i][0] = scores[i];
      pairs[i][1] = ages[i];
    }

    // Sort by score ascending, then age ascending
    Arrays.sort(pairs, (a, b) -> a[0] == b[0] ? Integer.compare(a[1], b[1]) : Integer.compare(a[0], b[0]));

    // Compress distinct ages to ranks 0 .. m - 1
    TreeSet<Integer> uniqueAgesSet = new TreeSet<>();
    for (int[] pair : pairs) {
      uniqueAgesSet.add(pair[1]);
    }

    ArrayList<Integer> uniqueAges = new ArrayList<>(uniqueAgesSet);
    HashMap<Integer, Integer> ageId = new HashMap<>();
    for (int i = 0; i < uniqueAges.size(); i++) {
      ageId.put(uniqueAges.get(i), i);
    }

    SegmentTree segtree = new SegmentTree(uniqueAges.size());

    int result = 0;

    // Players in sorted order: best team ending at each player
    for (int i = 0; i < size; i++) {
      int score = pairs[i][0];
      int age = pairs[i][1];
      int index = ageId.get(age);

      // Best team among earlier players with age <= current age
      int best = segtree.query(0, index);
      int current = best + score;

      segtree.update(index, current);
      result = Math.max(result, current);
    }

    return result;
  }

  // Iterative max segment tree with point update and inclusive range query
  private class SegmentTree {
    private int size;
    private final int[] tree;

    public SegmentTree(int n) {
      this.size = n;

      // Round the size up to a power of two
      while ((this.size & (this.size - 1)) != 0) {
        this.size++;
      }

      this.tree = new int[this.size << 1];
    }

    // Raise the leaf to at least value, then rebuild its ancestors
    public void update(int index, int value) {
      int position = this.size + index;
      this.tree[position] = Math.max(this.tree[position], value);
      position >>= 1;

      while (position >= 1) {
        this.tree[position] = Math.max(this.tree[position << 1], this.tree[position << 1 | 1]);
        position >>= 1;
      }
    }

    // Maximum over leaves in [left, right], both inclusive
    public int query(int left, int right) {
      int result = 0;

      // Convert to a half-open range [left, right) over the leaf layer
      left += this.size;
      right += this.size + 1;

      while (left < right) {
        if ((left & 1) == 1) {
          result = Math.max(this.tree[left++], result);
        }

        if ((right & 1) == 1) {
          result = Math.max(this.tree[--right], result);
        }

        left >>= 1;
        right >>= 1;
      }

      return result;
    }
  }
}