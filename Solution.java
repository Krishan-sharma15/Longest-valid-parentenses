import java.util.*;

public class Solution{
    public static int checkParentheses(String a) {
        Stack<Integer> st = new Stack<>();
        st.push(-1);
        int b = 0;

        for (int c = 0; c < a.length(); c++) {
            if (a.charAt(c) == '(') {
                st.push(c);
            } else {
                st.pop();
                if (st.isEmpty()) {
                    st.push(c);
                } else {
                    b = Math.max(b, c - st.peek());
                }
            }
        }
        return b;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter parentheses string: ");
        String str = sc.nextLine();

        int ans = checkParentheses(str);
        System.out.println("Longest valid length: " + ans);
        sc.close();
    }
}
