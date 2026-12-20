class Solution {
    public int finalValueAfterOperations(String[] operations) {
        int X;
        int ans = 0;
        for(int i = 0; i<operations.length; i++){
            if(operations[i].equals("++X") || operations[i].equals("X++")){
                ans +=1;
            } else{
                ans -=1;
            }
        }
        return ans;
    }
}