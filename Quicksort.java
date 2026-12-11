public class Quicksort {
    public static void quickSort(int[] arr,int low,int high ){
        if(low<high){
            int pivot=partion(arr,low,high);
            quickSort(arr,low,pivot-1);
            quickSort(arr,pivot+1,high);
        }
    }
    public static int partion(int[] arr, int low , int high){
        int pivot=arr[low];
        int i=low+1;
        int j=high;
        while(i<=j){
            while(i<=high && arr[i]<=pivot){
                i++;
            }
            while(j>low && arr[j]>pivot){
                j--;
            }
            if(i<j){
                int temp=arr[i];
                arr[i]=arr[j];
                arr[j]=temp;
            }
            else{
                int temp=arr[j];
                arr[j]=pivot;
                pivot=temp;
            }
        }
        return j;
    }
    public static void main(String args[]){
        int arr[]={10,20,50,43,2,9,66};
        int n=arr.length;
        int low=0;
        int high=n-1;
        quickSort(arr,low,high);
        System.out.println(java.util.Arrays.toString(arr));   }
}
