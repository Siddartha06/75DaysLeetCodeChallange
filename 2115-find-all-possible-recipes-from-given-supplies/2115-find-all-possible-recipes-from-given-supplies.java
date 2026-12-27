class Solution {
    public List<String> findAllRecipes(String[] r, List<List<String>> in, String[] s) {
        List<String> list = new ArrayList<>();
        int n = in.size();
        HashSet<String> sup = new HashSet<>(Arrays.asList(s));
        boolean [] notHaving = new boolean [n];
        boolean check = true;
        while(check){
            check = false;
        for(int i =0;i<n;i++){
            if(notHaving[i]) {
                    continue;
                }
                boolean possible = true;
            for(int j =0;j<in.get(i).size();j++){
                String val = in.get(i).get(j);
                if(!sup.contains(val)){
                    possible = false;
                    break;
                }   
            }

            if(possible){
                sup.add(r[i]);
                notHaving[i]= true;
                check = true;
            }

            
        }

        }
        
         for (int i = 0; i < n; i++) {
            if (notHaving[i]) {
             list.add(r[i]);
            }
        }
       

        
         return list;
    }
}