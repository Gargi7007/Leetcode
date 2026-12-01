class Solution {
    public int findInMountainArray(int target, MountainArray mountainArr) {
        int length = mountainArr.length();
        int peak = peakIndexInMountainArray(mountainArr, length);
        
        // Search the ascending left side first for the minimum index
        int firstTry = binarySearch(mountainArr, target, 0, peak);
        if (firstTry != -1) {
            return firstTry;
        }
        
        // Search the descending right side if not found
        return binarySearch(mountainArr, target, peak + 1, length - 1);
    }

    private int peakIndexInMountainArray(MountainArray mountainArr, int length) {
        int start = 0;
        int end = length - 1;

        while (start < end) {
            int mid = start + (end - start) / 2;

            if (mountainArr.get(mid) > mountainArr.get(mid + 1)) {
                end = mid;
            } else {
                start = mid + 1;
            }
        }
        return start;
    }

    private int binarySearch(MountainArray mountainArr, int target, int start, int end) {
        // Check if the subarray is sorted in ascending or descending order
        boolean isAscending = mountainArr.get(start) < mountainArr.get(end);

        while (start <= end) {
            int mid = start + (end - start) / 2;
            int midVal = mountainArr.get(mid); // Cache value to save API calls

            if (midVal == target) {
                return mid;
            }

            if (isAscending) {
                if (midVal < target) {
                    start = mid + 1;
                } else {
                    end = mid - 1;
                }
            } else {
                if (midVal > target) {
                    start = mid + 1;
                } else {
                    end = mid - 1;
                }
            }
        }
        return -1;
    }
}