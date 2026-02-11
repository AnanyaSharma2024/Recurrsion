public class firstOccurance {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5, 4, 6};
        int target = 4;
        System.out.println(firstOccurance(arr, target, 0));
    }
    public static int firstOccurance(int[] arr, int target, int index){
        if(arr[index] == target){
            return index;
        }
        return firstOccurance(arr, target, index + 1);
    }
}