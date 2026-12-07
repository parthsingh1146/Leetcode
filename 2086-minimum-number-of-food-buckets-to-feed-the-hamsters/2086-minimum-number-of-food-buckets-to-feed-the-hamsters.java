class Solution {
    public int minimumBuckets(String hamsters) {
        char[] hamArray = hamsters.toCharArray();
        // if(hamArray.length < 2){
        //     return -1;
        // }
        int count = 0;
        for(int i = 0;i < hamArray.length;i++){
            if(hamArray[i] == 'H'){
                // check left right
                // if no empty position return -1
                if(hamArray[i] == 'H' && hamArray.length == 1){
                    return -1;
                }
                else if(hamArray.length == 1){
                    return 0;
                }
                if(i>0 && i < hamArray.length - 1 && hamArray[i-1] == 'H' && hamArray[i+1] == 'H'){
                    return -1;
                }
                if(i == 0 && hamArray[i+1] == 'H'){
                    return -1;
                }
                if(i == hamArray.length - 1 && hamArray[i-1] == 'H'){
                    return -1;
                }
                if(i>0 && i < hamArray.length - 1 && (hamArray[i - 1] == 'F' || hamArray[i + 1] == 'F')){
                    continue;
                }
                // place 'F' at index i + 1 if isEmpty else at i - 1
                if(i < hamArray.length - 1 && hamArray[i+1] == '.'){
                    hamArray[i+1] = 'F';
                    count++;
                }
                else if(i > 0 && hamArray[i - 1] == '.'){
                    hamArray[i-1] = 'F';
                    count++;
                }
            }
        }
        return count;
    }
}