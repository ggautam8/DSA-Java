package SortingAlgos_II;

import java.util.Arrays;

public class MergeSort {
    public static void main(String[] args) {
        int[] arr = {9, 2, 3, 1, 8, 5, 2};

          int[] result = divideArr(arr);

          for(int i = 0; i < result.length; i++){
              System.out.println(result[i]);
          }
    }
//    public static int[] mergeSort(int[] arr){
//          divideArr();
//    }

    public static int[] divideArr(int[] arr /*int[] temp*/){
        if(arr.length == 1){
            return new int[]{arr[0]};
        }
        if(arr.length == 0){
            return new int[]{};
        }

        int low = 0;
        int high = arr.length - 1;

        int mid = (low + high) / 2;
        int [] leftArr = new int[mid + 1];

        for (int i = 0; i < mid + 1; i++){
            leftArr[i] = arr[i];
        }

        int[] rightArr = new int[high - mid];
        for(int i = mid + 1; i <= high; i++){
            rightArr[i - mid - 1] = arr[i];
        }

        divideArr(leftArr);
        divideArr(rightArr);

        
        return mergeArr(leftArr, rightArr);
    }

    public static int[] mergeArr(int[] leftArr, int[] rightArr){
        int left = 0;
        int right = 0;
        int k = 0;

        int[] res = new int[leftArr.length + rightArr.length];
//                       L
//                                          R
//      leftArr = {2, 4}     rightArr = {3, 5}

        while(left < leftArr.length && right < rightArr.length){
            if(leftArr[left] <= rightArr[right]){
                res[k] = leftArr[left];
                left++;
            }
            else{
                res[k] = rightArr[right];
                right++;
            }
            k++;
        }

        while (left < leftArr.length) {
            res[k] = leftArr[left];
            left++;
            k++;
        }

        while (right < rightArr.length) {
            res[k] = rightArr[right];
            right++;
            k++;
        }

        return res;
    }
}
