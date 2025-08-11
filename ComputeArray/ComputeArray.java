public class ComputeArray {
    public static int[] computeArray(int[] array) {
        // your code here
        if (array == null) {
            return new int[0];
        }
         int[] res = new int[array.length];

for (int i = 0; i < array.length; i++) {
    int val = array[i];
    int n = array[i] % 3;
    if (n == 0) {
        res[i] = val * 5;
    } else if (n == 1) {
        res[i] = val + 7;
    } else {
        res[i] = val;
    }
}
return res;
}
}