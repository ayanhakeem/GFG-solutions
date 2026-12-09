class Solution {
    static int checkString(String s) {
        // code here
        int vc=0;
        int cc=0;
        for(int i=0;i<s.length();i++){
            if(s.charAt(i)=='a' || s.charAt(i)=='e' || s.charAt(i)=='i' || s.charAt(i)=='o' || s.charAt(i)=='u'){
                vc++;
            }else{
                cc++;
            }
        }
        if(vc>cc) return 1;
        else if(vc<cc) return -1;
        
        return 0;
    }
}