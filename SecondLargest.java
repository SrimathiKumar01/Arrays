class SecondLargest {
    public int secondLargestElement(int[] nums) {
    int lar=nums[0];
    int sl=-1;
    for(int i=0;i<nums.length;i++){
        if(nums[i]>lar){
            lar=nums[i];
        }

    }
    for(int i=0;i<nums.length;i++){
        if(nums[i]>sl && nums[i]!=lar){
            sl=nums[i];
        }
    }
    return sl;

    }
}