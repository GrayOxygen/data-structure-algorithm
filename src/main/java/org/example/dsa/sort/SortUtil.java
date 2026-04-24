package org.example.dsa.sort;

import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;

public class SortUtil {


    /**
     * 构建最大堆：O(n)
     * 每次调整堆：O(log n)，总共需要调整 n-1 次。
     * tc 总时间复杂度：O(n log n)。
     * <p>
     * sc: O(1), 原地排序算法，即不需要额外的空间
     * 不稳定排序，相同元素顺序可能会发生变化
     *
     * @param arr 升序数组
     */
    public static void heapSort(int[] arr) {
        int n = arr.length;

        // 1. 构建大顶堆
        for (int i = n / 2 - 1; i >= 0; i--) {
            // 依次从中节点位置调整为max heap，然后扩大，直到0，最终就是max heap
            heapify(arr, n, i);
        }

        // 2. 排序（升序）：根节点和尾节点交换，然后再对尾节点之前的树调整为max heap，最终尾部都是较大的值，从而形成升序
        for (int i = n - 1; i > 0; i--) {
            // 将堆顶（最大值）放到末尾
            swap(arr, 0, i);
            // 对剩余元素继续调整为大顶堆
            heapify(arr, i, 0);
        }
    }

    /**
     * 调整堆
     *
     * @param arr 数组
     * @param n   长度：调整的范围
     * @param i   根节点下标
     */
    private static void heapify(int[] arr, int n, int i) {
        int largest = i; // 根节点
        int left = 2 * i + 1; // 左子节点
        int right = 2 * i + 2; // 右子节点

        // 找最大值
        if (left < n && arr[left] > arr[largest]) {
            largest = left;
        }
        if (right < n && arr[right] > arr[largest]) {
            largest = right;
        }

        // 如果最大值不是根节点，交换并递归调整
        if (largest != i) {
            swap(arr, i, largest);
            // 调整后，子节点也会受到影响，则要递归调整
            heapify(arr, n, largest);
        }
    }

    private static void swap(int[] arr, int i, int j) {
        arr[i] ^= arr[j];
        arr[j] ^= arr[i];
        arr[i] ^= arr[j];
    }

    /**
     * tc: O(n*logn), sc: O(n)
     * 不用priorityqueue则自己可以实现一个queue，用数组做，支持offer（加入堆并调整堆）和poll（返回堆顶）
     *
     * @param nums
     * @param k
     * @return
     */
    public static Integer[] maxTopK(int[] nums, int k) {
        if (nums.length < 1) return new Integer[]{};
        // priority queue是基于最小堆实现
        PriorityQueue<Integer> minHeap = new PriorityQueue();
        for (int x : nums) {
            if (minHeap.size() < k) {
                minHeap.offer(x);
            } else if (x > minHeap.peek()) {
                // 移掉堆顶的最小数，所以留下的就会是top大
                minHeap.poll();
                // 替换为一个稍大数
                minHeap.offer(x);
            }
        }
        return minHeap.toArray(new Integer[]{});
    }

    public static Integer[] minTopK(int[] nums, int k) {
        if (nums.length < 1) return new Integer[]{};
        // 使用最大堆
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>((o1, o2) -> o2 - o1);
        for (int x : nums) {
            if (maxHeap.size() < k) {
                maxHeap.offer(x);
            } else if (x < maxHeap.peek()) {
                // 移掉堆定的最大数，所以留下的会是最小的top
                maxHeap.poll();
                // 替换一个稍大数
                maxHeap.offer(x);
            }
        }
        return maxHeap.toArray(new Integer[]{});
    }

    /**
     * tc：O(Nlogk)，其中 N 为数组的长度。我们首先遍历原数组，并使用哈希表记录出现次数，每个元素需要 O(1) 的时间，共需 O(N) 的时间。
     * 随后，我们遍历「出现次数数组」，由于堆的大小至多为 k，因此每次堆操作需要 O(logk) 的时间，共需 O(Nlogk) 的时间。二者之和为 O(Nlogk)。
     * <p>
     * sc：O(N)。哈希表的大小为 O(N)，而堆的大小为 O(k)，共计为 O(N)。
     *
     * @param nums
     * @param k
     * @return
     */
    public static int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> freqMap = new HashMap<>();
        for (int n : nums) {
            freqMap.put(n, freqMap.getOrDefault(n, 0) + 1);
        }
        PriorityQueue<int[]> maxHeap = new PriorityQueue<>((o1, o2) -> o2[1] - o1[1]);
        for (Map.Entry entry : freqMap.entrySet()) {
            maxHeap.offer(new int[]{(int) entry.getKey(), (int) entry.getValue()});
        }

        int[] res = new int[k];
        int index = 0;
        while (k-- > 0) {
            res[index++] = maxHeap.poll()[0];
        }
        return res;
    }

    /**
     * 自己实现一个max heap
     *
     * @param nums
     * @param k
     * @return
     */
    public static int[] topKFrequent2(int[] nums, int k) {
        Map<Integer, Integer> freqMap = new HashMap<>();
        for (int n : nums) {
            freqMap.put(n, freqMap.getOrDefault(n, 0) + 1);
        }
        TopKFreqHeapQueue maxHeap = new TopKFreqHeapQueue(freqMap.size());
        for (Map.Entry entry : freqMap.entrySet()) {
            maxHeap.offer((int) entry.getKey(), (int) entry.getValue());
        }

        int[] res = new int[k];
        int index = 0;
        while (k-- > 0) {
            res[index++] = maxHeap.poll()[0];
        }
        return res;
    }

    /**
     * tc: O(n*logn)
     *
     * @param nums
     */
    public static void mergeSort(int[] nums) {
        mergeSort(nums, 0, nums.length - 1);
    }

    // 分治：以mid划分为两段，递归划分和归并
    public static void mergeSort(int[] nums, int start, int end) {
        if (start >= end) return;
        int mid = start + ((end - start) >> 1);
        mergeSort(nums, start, mid);
        mergeSort(nums, mid + 1, end);
        merge(nums, start, mid, end);
    }

    // 归并: 把两段合并为有序数组，然后替换原数组对应段
    public static void merge(int[] nums, int start, int mid, int end) {
        int[] temp = new int[end - start + 1];
        int p1 = start, p2 = mid + 1, index = 0;
        while (p1 <= mid && p2 <= end) {
            if (nums[p1] <= nums[p2]) {
                temp[index++] = nums[p1++];
            } else {
                temp[index++] = nums[p2++];
            }
        }
        while (p1 <= mid) temp[index++] = nums[p1++];
        while (p2 <= end) temp[index++] = nums[p2++];
        for (int i = 0; i < temp.length; i++) {
            nums[start + i] = temp[i];
        }
    }

}