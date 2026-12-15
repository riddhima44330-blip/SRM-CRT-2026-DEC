class Solution {
    public int withoutconsecutiveones(int n) {
      if(n=0){
        return 1;
      }
      if(n = 1) {
            return 2;
        }
      if(n=2){
        return 3;
      }

        return withoutconsecutiveones(n-1) + withoutconsecutiveones(n-2);
    }
}
