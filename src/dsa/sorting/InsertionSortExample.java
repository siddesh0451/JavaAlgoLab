package dsa.sorting;

public class InsertionSortExample {

    public static void insertionSort(int[] arr) {

        int n = arr.length;

        for (int i = 1; i < n; i++) {
            int key = arr[i];
            int j = i - 1;

            while (j >= 0 && arr[j] > key) {
                arr[j + 1] = arr[j];
                j = j - 1;
            }

            arr[j+1]= key;

            printArray(arr, i);

        }
    }

        public static void printArray(int[] arr, int pass){
            System.out.print("After pass " + pass + ": ");
            for(int num : arr){
                System.out.print(num + " ");
            }
            System.out.println();
        }

        public static void main(String[] args){
            int[] arr = {7, 3, 5, 2, 1};

            System.out.println("Original array:");
            for(int num : arr){
                System.out.print(num + " ");
            }
            System.out.println("\n");

            insertionSort(arr);

            System.out.println("\nSorted array:");
            for(int num : arr){
                System.out.print(num + " ");
            }
        }

    }
