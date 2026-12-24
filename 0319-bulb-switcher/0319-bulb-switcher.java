// class Solution {
//     public int bulbSwitch(int n) {
//         boolean[] bulb = new boolean[n + 1];
//         for (int i = 1; i <= n; i++)
//             for (int j = i; j <= n; j += i)
//                 bulb[j] = !bulb[j];
//         int count = 0;
//         for (int i = 1; i <= n; i++)
//             if (bulb[i]) count++;
//         return count;
//     }
// }
class Solution {
    public int bulbSwitch(int n) {
        int res = 0;
        long i = 1;

        while (i * i <= n) {
            res++;
            i++;
        }

        return res;
    }
}