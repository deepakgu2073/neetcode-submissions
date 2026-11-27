class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        HashMap<Integer, Integer> hsmp = new HashMap<>();
        Arrays.sort(nums);
        for (int i = 0; i < nums.length - 2; i++) {
            if(i!=0 && nums[i] == nums[i-1]) continue;
            for (int j = i + 1; j < nums.length - 1; j++) {
                int k = binarySearch(nums, (-1)*(nums[i]+nums[j]), j+1);
                if(k == -1) continue;
                    if (nums[i] + nums[j] + nums[k] == 0) {
                        if (hsmp.containsKey(nums[i]) && (hsmp.get(nums[i]) == nums[j]))
                            continue;
                        else {
                            ans.add(new ArrayList<>(List.of(nums[i], nums[j], nums[k])));
                            hsmp.put(nums[i],nums[j]);
                        }
                    }
                
            }
        }
        return ans;
    }

    public static int binarySearch(int[] arr, int target, int start){
        
        int end = arr.length-1; 
        while( start<=end){
            int mid = start + (end-start)/2;
            if(arr[mid] == target) return mid;
            else if(arr[mid]<target) start = mid +1;
            else if(arr[mid]>target) end = mid-1;
        }
        return -1;
    }
}
