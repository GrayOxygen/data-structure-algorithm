package org.example.dsa.string;

public class StrUtil {
    /**
     * 双指针法
     * tc: O(n), sc: O(1)
     * 总执行次数为s.length/2，所以tc为O(n)
     *
     * @param s
     */
    public static void reverseString(char[] s) {
        int left = 0, right = s.length - 1;
        while (left < right) {
            char temp = s[right];
            s[right] = s[left];
            s[left] = temp;
            left++;
            right--;
        }
    }

    /**
     * 优化下数据交换的高效算法，利用异或特性，a^b^b=a
     *
     * @param s
     */
    public static void reverseString2(char[] s) {
        int left = 0, right = s.length - 1;
        while (left < right) {
            s[left] ^= s[right];
            s[right] ^= s[left];// left存到了right中
            s[left] ^= s[right];// right存到了left中
            left++;
            right--;
        }
    }

    /**
     * tc: O(n), sc: O(1)
     * 划分为n/k个区域，每个区域内执行约k/2次即翻转，所以总时间约为n次
     *
     * @param str
     * @param k
     * @return
     */
    public static String reverseStr(String str, int k) {
        // 分块处理
        char[] c = str.toCharArray();
        int segs = str.length() / (2 * k);
        int remain = str.length() % (2 * k);
        for (int i = 0; i < segs; i++) {
            int left = 2 * i * k;
            int right = 2 * i * k + k - 1;
            while (left < right) {
                char temp = c[right];
                c[right] = c[left];
                c[left] = temp;
                left++;
                right--;
            }
        }
        if (remain <= 0) {
            return new String(c);
        }
        // 翻转字符串
        int left = 2 * segs * k;
        int right = Math.min(str.length() - 1, left + k - 1);
        while (left < right) {
            char temp = c[right];
            c[right] = c[left];
            c[left] = temp;
            left++;
            right--;
        }
        return new String(c);
    }

    /**
     * tc: O(n), sc: O(n)
     *
     * @param s
     * @return
     */
    public static String replaceNum(String s) {
        char[] c = new char[s.length() * 6];
        int index = 0;
        for (char t : s.toCharArray()) {
            if (t >= '0' && t <= '9') {
                c[index++] = 'n';
                c[index++] = 'u';
                c[index++] = 'm';
                c[index++] = 'b';
                c[index++] = 'e';
                c[index++] = 'r';
            } else {
                c[index++] = t;
            }
        }
        return new String(c).substring(0, index);
    }

    /**
     * tc: O(n), sc: O(n)
     * 字符串翻转一般都能用收尾互换，缩小范围来实现，但下面的方法更简洁
     *
     * @param s
     * @return
     */
//    public static String reverseWords(String s) {
//        List<Integer> starts = new ArrayList<>();
//        boolean markedStart = false;
//        // 得到每个单词的开始index
//        for (int i = 0; i < s.toCharArray().length; i++) {
//            if (s.charAt(i) != ' ' && !markedStart) {
//                markedStart = true;
//                starts.add(i);
//            }
//            if (s.charAt(i) == ' ') {
//                markedStart = false;
//            }
//        }
//        // 翻转头index
//        int left = 0, right = starts.size() - 1;
//        while (left < right) {
//            int temp = starts.get(right);
//            starts.set(right, starts.get(left));
//            starts.set(left, temp);
//            left++;
//            right--;
//        }
//        // 拼接单词
//        char[] c = new char[s.length()];
//        int k = 0;
//        for (int i = 0; i < starts.size(); i++) {
//            int j = starts.get(i);
//            while (j <= s.length() - 1 && s.charAt(j) != ' ') {
//                c[k++] = s.charAt(j);
//                j++;
//            }
//            if (i != starts.size() - 1) {
//                c[k++] = ' ';
//            }
//        }
//        return new String(c).substring(0, k);
//    }

    /**
     * tc: O(n), sc: O(n)
     * 从尾部依次获取有效的单词
     *
     * @param s
     * @return
     */
    public static String reverseWords(String s) {
        int i = s.length() - 1;
        char[] res = new char[s.length()];
        int index = 0;
        while (i >= 0) {
            // 跳过空格，获取单个单词首尾位置
            while (i >= 0 && s.charAt(i) == ' ') i--;
            int end = i;

            while (i >= 0 && s.charAt(i) != ' ') i--;
            int start = i + 1;

            if (start < 0 || end < 0) {
                break;
            }

            if (index > 0) {
                res[index++] = ' ';
            }
            // 读取单词
            for (int j = start; j <= end; j++) {
                res[index++] = s.charAt(j);
            }
        }
        return new String(res, 0, index);
    }

    /**
     * tc: O(n), sc: O(n)
     *
     * @param s
     * @param k
     * @return
     */
//    public static String rotateStr(String s, int k) {
//        if (k > s.length()) {
//            return "";
//        }
//
//        char[] res = new char[s.length()];
//        int index = 0;
//        for (int i = s.length() - k; i < s.length(); i++) {
//            res[index++] = s.charAt(i);
//        }
//        for (int i = 0; i < s.length() - k; i++) {
//            res[index++] = s.charAt(i);
//        }
//        return new String(res);
//    }

    /**
     * tc仍是O(n)，但空间复杂度得到了优化，为O(1)
     *
     * @param s
     * @param k
     * @return
     */
    public static String rotateStr(String s, int k) {
        if (k > s.length()) {
            return "";
        }
        // copy data not create a char array memory
        char[] c = s.toCharArray();
        reverse(c, 0, c.length - 1);
        reverse(c, 0, k - 1);
        reverse(c, k, c.length - 1);
        return new String(c);
    }

    public static void reverse(char[] c, int left, int right) {
        while (left < right) {
            char temp = c[right];
            c[right] = c[left];
            c[left] = temp;
            left++;
            right--;
        }
    }


    /**
     * tc: O(n), sc: O(1)
     *
     * @param haystack
     * @param needle
     * @return
     */
    public static int findFirstSubStr(String haystack, String needle) {
        int i = 0, j = 0, start = -1;
        while (i < haystack.length() && j < needle.length()) {
            if (haystack.charAt(i) == needle.charAt(j)) {
                if (start < 0) {
                    start = i;
                }
                i++;
                j++;
            } else {
                i++;
                j = 0;
                start = -1;
            }
        }
        return start;
    }

    /**
     * tc: O(n), sc: O(1)
     *
     * @param s
     * @return
     */
    public static boolean repeatedSubstringPattern(String s) {
        if (s.length() <= 1) {
            return true;
        }

        // 定位到pattern
        int left = 0;
        int right = -1;
        for (int i = 1; i < s.length(); i++) {
            if (s.charAt(i) == s.charAt(0)) {
                right = i - 1;
                break;
            }
        }
        if (right < 0) {
            return false;
        }

        // 比较后续是否都由pattern组成
        int patternLen = right - left + 1;
        for (int i = right + 1; i < s.length(); i++) {
            if (s.charAt(i) != s.charAt((i - right - 1) % patternLen)) {
                return false;
            }
        }
        if ((s.length() - 1 - right - 1) % patternLen != patternLen - 1) {
            return false;
        }
        return true;
    }

    static class MyStrBuffer {
        private char[] value;
        private int count;

        public MyStrBuffer() {
            this.value = new char[8];
        }

        public MyStrBuffer(int cap) {
            this.value = new char[cap];
        }

        private void ensureCapacity(int len) {
            if (len <= count) {
                return;
            }
            int newCapacity = Math.max(len, (value.length << 1));
            char[] newValue = new char[newCapacity];
            System.arraycopy(value, 0, newValue, 0, count);
            value = newValue;
        }

        public MyStrBuffer append(String s) {
            if (s == null) s = "null";
            int l = s.length();
            ensureCapacity(count + l);
            s.getChars(0, l, value, count);
            count += l;
            return this;
        }

        public MyStrBuffer append(char c) {
            ensureCapacity(count + 1);
            value[count++] = c;
            return this;
        }

        public int length() {
            return count;
        }

        public String toString() {
            return new String(value, 0, count);
        }
    }

    public static String append(String a, String b) {
        MyStrBuffer myStrBuffer = new MyStrBuffer();
        myStrBuffer.append(a).append(b);
        return myStrBuffer.toString();
    }
}