public class checkTwoArray {
    public static void main(String [] args){
        int arr1[] ={20,30,40,50,10};
        int arr2[] = {20,30,40,50,10};
    
        boolean equal = true;
        if(arr1.length != arr2.length){
            equal = false;
        }else{
            for(int i = 0; i<arr1.length; i++){
                if(arr1[i] != arr2[i]){
                    equal = false;
                    break;
                }
            }

        }
        System.out.println (equal ? "Arrays are equal" : "Arrays are not equal");

    }
    
}
