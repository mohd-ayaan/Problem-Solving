class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int n=s.length();
        StringBuilder sb=new StringBuilder();
        for(String str : words){  // O(m:length of words)
            sb.append(str); //O(k), k = maximum length of an individual word.

            if(sb.toString().equals(s))return true; //O(L), where L is the current length of StringBuilder. max O(n) could go 

            if(sb.length()>=s.length())return false;
        }        

        return false;


        // int n=s.length();
        // int i=0;

        // for(String str:words){
        //     for(char c: str.toCharArray()){
        //         if(i<n && c==s.charAt(i)){
        //             i++;
        //         }
        //         else{return false;}
        //     }
        //     if(i==n)return true;
        // }
        // return false;
    }
}