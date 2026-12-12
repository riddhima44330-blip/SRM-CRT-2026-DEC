class Solution {
    public int[] asteroidCollision(int[] asteroids) {

        Stack<Integer> st = new Stack<>();

        for(int i = 0; i < asteroids.length; i++) {

            if(st.isEmpty()) {
                st.push(asteroids[i]);
            }

            else if(asteroids[i] > 0) {
                st.push(asteroids[i]);
            }

            else if(asteroids[i] < 0 && st.peek() < 0) {
                st.push(asteroids[i]);
            }

            else if(asteroids[i] < 0 && st.peek() > 0) {

                if(-asteroids[i] > st.peek()) {
                    st.pop();
                    i--;
                }
                else if(-asteroids[i] == st.peek()) {
                    st.pop();
                }
            }
        }

        int[] ans = new int[st.size()];

        for(int i = st.size()-1; i >= 0; i--) {
            ans[i] = st.pop();
        }

        return ans;
    }
}
