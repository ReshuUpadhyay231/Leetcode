class Solution {
    int par[];
    int rank[];

    public int find(int x){
        int res = x;
        if(par[x] != x){
            res = find(par[x]);
        }
        return par[x] = res;
    }

    public boolean union(int x , int y){
        int par1 = find(x);
        int par2 = find(y);

        if(par1 == par2) return false;

        if(rank[par1] > rank[par2]){
            par[par2] = par1;
        }else if(rank[par2] > rank[par1]){
            par[par1] = par2;
        }else{
            par[par1] = par2;
            rank[par2]++;
        }
        return true; 
    }
    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        //since i know that we can swap chars for a pair....and if there are two pairs(a,b) , (a,c)....so we can swap a,b,c..to get lexico smallest one.... 
        int n = s.length();
        par = new int[n];
        rank = new int[n];
        for(int i = 0; i < n; i++){
            par[i] = i;
            rank[i] = 1;
        }

        for(List<Integer> pair : pairs){
            if(find(pair.get(0)) != find(pair.get(1))) union(pair.get(0), pair.get(1));
        }
        Map<Integer, List<Integer>> hm = new HashMap<>();
        Map<Integer, List<Integer>> hm1 = new HashMap<>();
        for(int i = 0; i < par.length;i++){
            // System.out.print(par[i] + " ");
            find(i);//just to avoid path compression issue
            if(hm.containsKey(par[i])) {
                hm1.get(par[i]).add(i);
                hm.get(par[i]).add(i);
                continue;
            }
            hm.put(par[i] , new ArrayList<>());
            hm1.put(par[i] , new ArrayList<>());
            hm.get(par[i]).add(i);
            hm1.get(par[i]).add(i);
        }

        for (Map.Entry<Integer,List<Integer>> yo : hm.entrySet()) {
            int ke = yo.getKey();
            List<Integer> val = yo.getValue();
            List<Integer> val1 = hm1.get(ke);

            Collections.sort(val , (a,b) -> {
                return s.charAt(a) - s.charAt(b);
            });
            Collections.sort(val1 , (a,b) -> {
                return a - b;
            });
        }
        char ans[] = new char[n];
        StringBuilder sb = new StringBuilder();

        for (Map.Entry<Integer,List<Integer>> yo : hm.entrySet()) {
            int ke = yo.getKey();
            List<Integer> val = hm.get(ke);
            List<Integer> val1 = hm1.get(ke);

            for(int i = 0; i < val.size(); i++){ 
                ans[val1.get(i)] = s.charAt(val.get(i));    
            }
        }

        for(int i= 0; i < n;i++){
            sb.append(ans[i]);
        }

        return sb.toString();
    }
}
