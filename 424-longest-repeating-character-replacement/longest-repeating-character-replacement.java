class Solution {
    public int characterReplacement(String s, int k) {
        int n=s.length();
        int[] freq=new int[26];
        int maxfreq=0;
        int maxlen=0;
        int len=0;
        
        
            
            
            int i=0;
            int j=0;
            while(j<n){
                freq[s.charAt(j)-'A']++;
                maxfreq=Math.max(maxfreq,freq[s.charAt(j)-'A']);
                
                while((j-i+1)-maxfreq>k){
                    freq[s.charAt(i)-'A']--;
                    i++;
                
                }
                if((j-i+1)-maxfreq<=k){
                    len=Math.max((j-i+1),len);
                }
                j++;

            

        }return len;
    }
}