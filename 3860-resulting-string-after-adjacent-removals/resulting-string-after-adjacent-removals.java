class Solution {
    public String resultingString(String s) {
        StringBuilder sb = new StringBuilder();
        int n = s.length();
        for(int i =0; i<n; i++){
            char curr = s.charAt(i);
            int len = sb.length();
            if(len>0){
                char pre = sb.charAt(len-1);
                int diff = Math.abs(curr - pre);
                if(diff ==1 || diff == 25){
                    sb.deleteCharAt(len-1);
                    continue;
                }
            }
            sb.append(curr);
        }
        return sb.toString();
    }
}