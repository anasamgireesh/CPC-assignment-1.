class Main {    

    private static int findmax(int[] nums){
        int n = nums.length;
        
        int totalsum = 0;
        int curr = 0;
        for(int i=0; i<n; i++){
            totalsum += nums[i];
            curr += i*nums[i];
        }
        
        int res = curr;
        
        for(int i=0; i<n; i++){
            int temp = curr - (totalsum - nums[i]) + (n-1)*(nums[i]);
            curr = temp;
            res = Math.max(temp, res);
        }
        
        return res;
    }
    
    public static void main(String[] args) {
        int n = 4;

        int[] nums = {8, 3, 1, 2};

        int answer = findmax(nums);

        System.out.println(answer);
    }
}