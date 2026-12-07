class Solution {
    public int minimumBuckets(String hamsters) {
        char[] hamArray = hamsters.toCharArray();
        int count = 0;
        for(int i = 0;i < hamArray.length;i++){
            if(hamArray[i] == 'H'){
                if(i>0 && hamArray[i - 1] == 'F'){
                    continue;
                }
                if(i < hamArray.length -1 && hamArray[i+1]=='.'){
                  count++;
                  hamArray[i+1]='F';
                }
                else if(i>0 && hamArray[i-1]=='.'){
                    count++;
                    hamArray[i-1]='F';
                }
                else{
                    return -1;
                }
            }
        }
        return count;
    }
}