package org.example.dsa.array;

/**
 * 第1次比较，区间长度为n
 * 第2次比较，区间长度为n / 2
 * 第3次比较，区间长度为n / 4
 * ...
 * 第k次比较，区间长度为n / 2^(k-1)
 * 所以当长度最终为1时即执行完，此时k-1 = log2(n)，所以tc为O(logn)
 */
public class BinarySearch {
    /**
     * search sorted array
     * [left, right]
     * time complexity: O(log₂(n)), space complexity: O(1)
     *
     * @param nums
     * @param target
     * @return
     */
    public static int search(int[] nums, int target) {
        if (nums.length < 1 || target > nums[nums.length - 1] || target < nums[0]) {
            return -1;
        }
        int left = 0, right = nums.length - 1;
        while (left <= right) {
            int mid = left + ((right - left) >> 1);
            if (nums[mid] == target) {
                return mid;
            }
            if (nums[mid] < target) {
                left = mid + 1;
            }
            if (nums[mid] > target) {
                right = mid - 1;
            }
        }
        return -1;
    }

    /**
     * [left, right)
     * time complexity: O(log₂(n)), space complexity: O(1)
     *
     * @param nums
     * @param target
     * @return
     */
    public static int search2(int[] nums, int target) {
        if (nums.length < 1 || target > nums[nums.length - 1] || target < nums[0]) {
            return -1;
        }
        int left = 0, right = nums.length;
        while (left < right) {
            int mid = left + ((right - left) >> 1);
            if (nums[mid] == target) {
                return mid;
            }
            if (nums[mid] < target) {
                left = mid + 1;
            }
            if (nums[mid] > target) {
                right = mid;
            }
        }
        return -1;
    }

    public static int searchInsert(int[] nums, int target) {
        int left = 0, right = nums.length - 1;
        while (left <= right) {
            int mid = left + ((right - left) >> 1);
            if (nums[mid] == target) {
                return mid;
            } else if (nums[mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return left;
    }

    public int[] searchRange(int[] nums, int target) {
        if (nums.length < 1) {
            return new int[]{-1, -1};
        }

        int left = 0, right = nums.length - 1;
        int leftIndex = -1;
        int rightIndex = -1;

        while (left <= right) {
            int mid = left + ((right - left) >> 1);
            if (nums[mid] >= target) {
                right = mid - 1;
            } else {
                left = mid + 1;
            }
            if (nums[mid] == target) {
                leftIndex = mid;
            }
        }

        left = 0;
        right = nums.length - 1;

        while (left <= right) {
            int mid = left + ((right - left) >> 1);
            if (nums[mid] <= target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
            if (nums[mid] == target) {
                rightIndex = mid;
            }
        }
        return new int[]{leftIndex, rightIndex};
    }

    public int mySqrt(int n) {
        int left = 0, right = n, r = 0;
        while (left <= right) {
            int mid = left + ((right - left) >> 1);
            // mid*mid会溢出，pow方法返回的是double所以没问题
            long power = (long) mid * mid;
            if (power == n) {
                return mid;
            } else if (power < n) {
                r = mid;
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return r;
    }

//    int left = 0, right = max, r = 0;
//        while (left <= right) {
//        int mid = left + ((right - left) >> 1);
//        int power = (int) Math.pow(mid, 2);
//        if (power == max) {
//            r = mid;
//            break;
//        } else if (power < max) {
//            r=mid;
//            left = mid + 1;
//        } else {
//            right = mid - 1;
//        }
//    }
//        return r;

    //    if (max <= 1) {
//        return max;
//    }
//    // 无需生成0,1,...,max-1的nums，因为下标和值正好相等
//    int left = 0, right = max / 2;
//        while (left <= right) {
//        int mid = left + ((right - left) >> 1);
//        long power = (long) mid * mid;
//        if (power == max) {
//            return mid;
//        } else if (power > max) {
//            right = mid - 1;
//        } else {
//            left = mid + 1;
//        }
//    }
//
//        return left - 1;
    public boolean isPerfectSquare(int max) {
        if (max <= 1) {
            return true;
        }
        int left = 0, right = max / 2;
        while (left <= right) {
            int mid = left + ((right - left) >> 1);
            // 注意会溢出
            long power = (long) mid * mid;
            if (power == max) {
                return true;
            } else if (power < max) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return false;
    }
}