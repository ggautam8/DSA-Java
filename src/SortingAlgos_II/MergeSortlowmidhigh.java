package SortingAlgos_II;

class Solution{
    public void merge(int[] arr, int low, int mid, int high){
        int[] res = new int[high - low + 1];

        int i = low;
        int j = mid + 1;
        int k = 0;

        while(i <= mid && j <= high){
            if(arr[i] <= arr[j]){
                res[k] = arr[i];
                i++;
            }
            else{
                res[k] = arr[j];
                j++;
            }
            k++;
        }

        while(i <= mid) {
            res[k] = arr[i];
            i++;
            k++;
        }

        while(j <= high) {
            res[k] = arr[j];
            j++;
            k++;
        }

        for (int x = low; x <= high; x++) {
            arr[x] = res[x - low];
        }

    }
    public void mergeSort(int[] arr, int low, int high){
        if(low >= high){
            return;
        }

        int mid = (low + high) / 2;

        mergeSort(arr, low, mid);
        mergeSort(arr, mid + 1, high);

        merge(arr, low, mid, high);
    }
}

public class MergeSortlowmidhigh {
    public static void main(String[] args) {
        Solution sol = new Solution();

        int[] arr = {5, 2, 8, 4, 1};

        sol.mergeSort( arr, 0, arr.length - 1);

        for(int i = 0; i < arr.length; i++){
            System.out.println(arr[i]);
        }
    }
}
