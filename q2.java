public class q2 {
    public int calPoints(String[] operations) {
        int[] scores = new int[operations.length];
        int idx = 0; // agla score kis index par aayega

        for (int i = 0; i < operations.length; i++) {
            String op = operations[i];

            if (op.equals("C")) {
                idx = idx - 1; // pichla score hatao
            } else if (op.equals("D")) {
                scores[idx] = scores[idx - 1] * 2; // pichle ka double
                idx = idx + 1;
            } else if (op.equals("+")) {
                scores[idx] = scores[idx - 1] + scores[idx - 2]; // pichle 2 ka sum
                idx = idx + 1;
            } else {
                scores[idx] = Integer.parseInt(op); // number store karo
                idx = idx + 1;
            }
        }

        int ans = 0;
        for (int i = 0; i < idx; i++) {
            ans = ans + scores[i];
        }
        return ans;
    }

   public static void main(String[] args) {
        q2 s = new q2();
        System.out.println(s.calPoints(new String[]{"5", "2", "C", "D", "+"})); // 30
        System.out.println(s.calPoints(new String[]{"1", "C"})); // 0
    }
}