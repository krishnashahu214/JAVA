package Sorting;

import java.util.ArrayList;
import java.util.Collections;

public class Lec43BucketSort {

    static void BucketSortMAM(float arr[]){
        int n = arr.length;
        // Buckets
        ArrayList<Float> buckets [] = new ArrayList[n];
        // Create empty buckets
        for (int i = 0; i < n; i++){
            buckets[i] = new ArrayList<Float>();
        }

        // Add elements into our bucket
        for (int i = 0; i < n; i++){
            float a = arr[i] * n;
            int bucket_index = (int) a;
            buckets[bucket_index].add(arr[i]);
        }

        // Sort each bucket individually
        for (int i = 0; i < buckets.length; i++){
            Collections.sort(buckets[i]);
        }

        // Merge all buckets to get final sorted array
        int index = 0;
        for (int i = 0; i < buckets.length; i++){
            ArrayList<Float> currentBucket = buckets[i];
            for (int j = 0; j < currentBucket.size(); j++){
                arr[index++] = currentBucket.get(j);
            }
        }

    }

    static void BucketSort(float arr[]){
        int n = arr.length;
        ArrayList<ArrayList<Float>> buckets = new ArrayList<>(n);

        // Create empty buckets
        for (int i = 0; i < n; i++){
            buckets.add(i, new ArrayList<Float>());
        }

        // Add elements in bucket
        for (int i = 0; i < n; i++){

            float a = arr[i] * n;
            int bucket_index = (int) a;
            buckets.get(bucket_index).add(arr[i]);

        }

        // Sort elements of every bucket
        for (int i = 0; i < n; i++){
            Collections.sort(buckets.get(i));
        }

        // Add all the elements int the array from the arrayList of arrayList
        int index = 0;
        for (int i = 0; i < n; i++){
            for (int j = 0; j < buckets.get(i).size(); j++){
                arr[index++] = buckets.get(i).get(j);
            }
        }

    }

    static void main(String[] args) {
        float arr[] = {0.5f, 0.4f, 0.3f, 0.2f, 0.1f};
        BucketSortMAM(arr); // This method uses Array of ArrayList to create buckets
        for (float val : arr){
            System.out.print(val + " ");
        }

        BucketSort(arr); // This method uses ArrayList of ArrayList to create buckets
        for (float val : arr){
            System.out.print(val + " ");
        }
    }
}
