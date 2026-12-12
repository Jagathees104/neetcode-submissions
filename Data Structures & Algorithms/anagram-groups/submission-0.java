class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        boolean[] visited = new boolean[strs.length];
        List<List<String>> anagrams = new ArrayList();
        for (int i = strs.length-1; i>=0; i--) {
            if(visited[i]){
                continue;
            }
            List<String> matches = new ArrayList();
            matches.add(strs[i]);
            visited[i]=true;
            for (int j=0;j<=i;j++) {    
                if (!visited[j] && isAnagram(strs[i], strs[j])) {
                        matches.add(strs[j]);
                        visited[j]=true;
                    }
            }
            anagrams.add(matches);
        }
        return anagrams;
    }

    private boolean isAnagram(String x , String y){
        if(x.length()!= y.length()){
            return false;
        }
        int[] count = new int[26];
        for(int i=0 ;i<x.length();i++){
            count[x.charAt(i)-'a']++;
            count[y.charAt(i)-'a']--;
        }
        for(int c:count){
            if(c!=0){
                return false;
            }
        }
        return true;
    }
}