public class searcheEle {
    public static void main (String [] args){
        int arr[] = {20,10,39,40,60,50};

        int find = 60;
        for (int i = 0; i<arr.length;i++){
            if(arr[i] == find){
                System.out.println("Element found at index: " + i);
                break;
            }
        }
    }
}
