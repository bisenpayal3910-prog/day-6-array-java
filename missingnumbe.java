public class missingnumbe {
    public static void main(String[] args) {
        int arr[] = {1,2,4,5,6};
        int n = 5;

        int Expactedsum = n* (n+1) / 2;
        int ActualSum = 0;

        for(int i = 0; i<arr.length; i++){
            ActualSum += arr[i];

        }
        System.out.println(ActualSum-Expactedsum);



    }
    
}
