 class Largest {
    public int secondLargestElement(int[] nums) {
    int lar=nums[0];

    for(int i=0;i<nums.length;i++){
        if(nums[i]>lar){
            lar=nums[i];
        }

    }
    return lar;
}
 }
   
