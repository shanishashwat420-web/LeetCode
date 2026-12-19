class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int n = s.length();
        String str = "";
        for(int i =0;i<words.length;i++){
            str+=words[i];
            if(str.length()==n && s.equals(str)) return true;
        }
        return false;
    }
}