class Solution {
    public int[] getSneakyNumbers(int[] nums) {
        ArrayList<Integer> li = new ArrayList<>();
        ArrayList<Integer> list = new ArrayList<>();

        
        int j =0;
        for(int i =0;i<nums.length;i++){
            if(!li.contains(nums[i])){
                li.add(nums[i]);
            }
            else {
                list.add(nums[i]);
            }
        }
        int n = list.size();
        int [] arr = new int[n];
        for(int i = 0;i<list.size();i++){
            arr[i]= list.get(i);
        }
        Arrays.sort(arr);
        return arr;
    }
}