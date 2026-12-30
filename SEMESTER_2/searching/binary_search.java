public class binary_search {
    public static int binary(int nums[],int start,int last,int key){
        if (start>last){
            return -1;
        }
        int mid= start + (last-start)/2;
        if (nums[mid]==key){
            return mid;
        }
        if (key>nums[mid]){
            return binary(nums, mid+1, last, key);
        }
        return binary(nums, start, mid-1, key);

    }
    public static void main(String[] args) {
        int nums[]={1,2,3,4,5,6,7,8,9};
        int key=5;
        int result=binary(nums,0,nums.length-1,key);
        if (result==-1){
            System.out.println("Element not found");
        }
        else{
            System.out.println("Element found at index: "+result);
        }
    }
}
