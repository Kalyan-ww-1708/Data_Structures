package Arrays;

public class LinearSearch {
    public static void main(String[] args) {
        int[] arr = {1,4,15,16,65,17,81,22,66,898};
        int target = 150;
        boolean find = search(arr,target);
        if(find){
            System.out.println("Found");
        }else{
            System.out.println("Not Found");
        }
    }
    public static boolean search(int[] arr,int target){

        int n = arr.length;

        for(int i=0;i<n;i++){

            if(arr[i] == target){
                return true;
            }
        }
        return false;
    }
}
