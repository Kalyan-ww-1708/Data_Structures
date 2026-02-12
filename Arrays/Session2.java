package Arrays;

public class Session2 {
    public static void main(String[] args) {
        
       intArray();
       strArray();
    }

    public static void strArray(){
        String[] arr = new String[10];

        arr[0] = "Arutla";
        arr[1] = "Sai";
        arr[2] = "Kalyan";

        for(String i : arr){
            System.out.print(i+" ");
        }
    }
    public static void intArray(){
         int[] arr = new int[10];

        arr[0] = 4;
        arr[5] = 6;
        arr[1] = 14;
        arr[4] = 60;
        arr[8] = 44;
        arr[7] = 16;

        System.out.println(arr);

        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();
         for(int i : arr){
            System.out.print(i+" ");
        }
    }
}
