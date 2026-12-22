class Solution {
    public int minDeletion(String s, int k) {
        HashMap<Character,Integer> map= new HashMap<>();
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            map.put(ch,map.getOrDefault(ch,0)+1);
        }
        int min=Integer.MAX_VALUE;
        int n=map.size();
        if(n<=k){
            return 0;
        }
        ArrayList<Integer> list= new ArrayList<>(map.values());

       Collections.sort(list);
        int c=0;
       for(int i=0;i<n-k;i++){
            c+=list.get(i);
       }

        return c;
    }
}