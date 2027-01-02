public class QuickSort {
    public void quickSort(int[] arr, int low, int high) {
        // code here
        if (low >= high) {
            return;
        }
        
        int pi = partition(arr, low , high);
        
        quickSort(arr, low , pi-1);
        quickSort(arr, pi+1, high);
    }

    private int partition(int[] arr, int low, int high) {
        // code here
        int pivot = arr[high];
        int pi = low;
        
        for (int i = 0; i < high; i++) {
            if (arr[i] < pivot) {
                swap(arr, i, pi);
                pi++;
            }
        }
        
        swap(arr, pi, high);
        
        return pi;
    }
    
    public void swap(int arr[], int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
}
