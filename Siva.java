package recursions;

class Solution {

    public void sai(String name, int count, int n) {
        if (count == n)
            return;

        System.out.println(name);
        sai(name, count + 1, n);
    }
}

public class Siva {
    public static void main(String[] args) {

        Solution sol = new Solution();
        int n = 3;
        String name = "Asish";

        sol.sai(name, 0, n);
    }
}
