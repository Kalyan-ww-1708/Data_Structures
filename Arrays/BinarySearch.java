package Arrays;

// In binary Search Sometimes 
/* we use  while(left<right) and sometimes we use while(left <= right) to decide when to use what 
    For classic binary search we use 
    while(left<= right) and start = mid + 1; end = mid - 1;
    For  Cases like range such as first Occurance last occurance  we use while(left < right) and start = mid and end = mid;

    Find exact elementwhile (l <= r) l = mid + 1, r = mid - 1
    Find first / last / boundwhile (l < r)l = mid or r = mid

*/
public class BinarySearch {
    public static void main(String[] args) {
        int[] arr = {1,4,5,8,10,19,22,27,35,44,46,81,102,111,115};
        boolean find = Search(arr, 4);
        if(find){
            System.out.println("Found");
        }else{
             System.out.println("Not Found");
        }
        
    }
    public static boolean Search(int[] arr, int target){
        int n = arr.length;
        int left  = 0, right = n-1;
        while(left <= right){
            int mid = left + (right - left)/ 2;
            if(arr[mid] == target){
                return true;
            }
            else if(arr[mid] < target){
                left = mid + 1;
            }else{
                right = mid - 1;
            }
        }
        return false;
    }
}
