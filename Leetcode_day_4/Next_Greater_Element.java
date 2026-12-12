class Solution {
    public ArrayList<Integer> nextLargerElement(int[] arr) {
        // code here
        Stack <Integer> st=new Stack<>();
        ArrayList<Integer> arr1=new ArrayList<>();
        for(int i=0;i<arr.length;i++){
            arr1.add(-1);
        }
        for(int i=arr.length-1;i>=0;i--){
            while(!st.isEmpty()&&st.peek()<=arr[i]){
                st.pop();
            }
            if(!st.isEmpty()){
                arr1.set(i,st.peek());
            }
        st.push(arr[i]);
        }
        return arr1;
    }
    
}
