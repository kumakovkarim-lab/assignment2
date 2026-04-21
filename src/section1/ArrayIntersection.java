package section1;

public class ArrayIntersection {
    public static IntArray intersect(int[] a, int[] b) {
        IntArray result = new IntArray();

        for (int i = 0; i < a.length; i++) {
            boolean foundInB = false;
            for (int j = 0; j < b.length; j++) {
                if (a[i] == b[j]) {
                    foundInB = true;
                    break;
                }
            }

            if (foundInB) {
                boolean alreadyInResult = false;
                for (int k = 0; k < result.size(); k++) {
                    if (result.get(k) == a[i]) {
                        alreadyInResult = true;
                        break;
                    }
                }
                if (!alreadyInResult) {
                    result.add(a[i]);
                }
            }
        }
        return result;
    }
}