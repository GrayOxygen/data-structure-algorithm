package org.example.dsa.sort;

public class TopKFreqHeapQueue {
    private int[][] heap;
    private int size;

    TopKFreqHeapQueue(int capacity) {
        heap = new int[capacity][2];
        size = 0;
    }

    public void offer(int num, int freq) {
        // 加到最后
        heap[size][0] = num;
        heap[size][1] = freq;
        // 和父节点比较，一直比较到根节点为止，即调整为max heap
        shiftUp(size);
        size++;
    }

    public void shiftUp(int i) {
        while (i > 0) {
            int p = (i - 1) / 2;
            // 父节点已经最大
            if (heap[i][1] <= heap[p][1]) break;
            // 保证父节点最大
            swap(i, p);
            i = p;
        }
    }

    public int[] poll() {
        if (size == 0) return null;
        int[] r = heap[0];
        heap[0] = heap[size - 1];
        size--;
        // 参考heap sort，根节点和尾部交换，然后根节点以下调整为max heap
        shiftDown(0);
        return r;
    }

    private void shiftDown(int i) {
        // 存在子节点就向下调整
        while (2 * i + 1 < size) {
            int left = 2 * i + 1;
            int right = 2 * i + 2;
            int largest = i;
            if (left < size && heap[left][1] > heap[largest][1]) largest = left;
            if (right < size && heap[right][1] > heap[largest][1]) largest = right;
            // 需要调整
            if (largest != i) {
                swap(i, largest);
                // 继续按新的根节点向下调整
                i = largest;
            }
        }
    }

    public void swap(int i, int j) {
        int[] tmp = heap[i];
        heap[i] = heap[j];
        heap[j] = tmp;
    }
}
