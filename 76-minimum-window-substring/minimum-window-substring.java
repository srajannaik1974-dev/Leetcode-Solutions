class Solution {
    public String minWindow(String s, String t) {
        int n=s.length();
        int m=t.length();
        if(n<m){
            return "";
        }
        HashMap<Character,Integer> tmap=new HashMap<>();
        for(int i=0;i<m;i++){
            tmap.put(t.charAt(i),tmap.getOrDefault(t.charAt(i),0)+1);
        }
        int j=0;
        int count=m;
        
        int minlen=Integer.MAX_VALUE;
        HashMap<Character,Integer> smap=new HashMap<>();
        String ans="";
        for(int i=0;i<n;i++){
            smap.put(s.charAt(i),smap.getOrDefault(s.charAt(i),0)+1);
            if(tmap.containsKey(s.charAt(i)) && smap.get(s.charAt(i))<=tmap.get(s.charAt(i))){
                count--;
            }
            while(count==0){
                int len=i-j+1;
                String sub=s.substring(j,i+1);
                if(len<minlen){
                    ans=sub;

                    minlen=len;
                }
                char ch=s.charAt(j);
                
                    smap.put(ch,smap.getOrDefault(ch,0)-1);
                
                if(tmap.containsKey(ch) && tmap.get(ch)>smap.get(ch)){
                    count++;
                }
                j++;
            }
        }return ans;

    }
}