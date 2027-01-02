class Solution {
    class Node{
        char ch; 
        int cnt;
        Node(char c, int cnt){
            this.ch = c;
            this.cnt = cnt;
        }
    }
    public String removeDuplicates(String s, int k) {
        int n = s.length();
        Stack<Node> st = new Stack<>();
        for(int i = 0; i < n; i++){
            char ch = s.charAt(i);
            if(!st.isEmpty() && st.peek().ch == ch){
                st.push(new Node(ch, st.peek().cnt+1));
            }else st.push(new Node(ch, 1));

            if(st.peek().cnt == k){
                for(int j = 0; j < k; j++){
                    st.pop();
                }
            }
        }

        String ans = "";
        while(!st.isEmpty()){
            ans = st.pop().ch + ans;
        }

        return ans;
    }
}