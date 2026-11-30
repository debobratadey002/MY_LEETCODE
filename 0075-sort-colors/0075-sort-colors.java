
class Solution {
    public void sortColors(int[] nums) {

        int count0 = 0;
        int count1 = 0;
        int count2 = 0;

        // Step 1: Count 0, 1 and 2
        for (int i = 0; i < nums.length; i++) {

            if (nums[i] == 0) {
                count0++;
            }
            else if (nums[i] == 1) {
                count1++;
            }
            else {
                count2++;
            }
        }

        // Step 2: Put all 0s
        int index = 0;

        while (count0 > 0) {
            nums[index] = 0;
            index++;
            count0--;
        }

        // Step 3: Put all 1s
        while (count1 > 0) {
            nums[index] = 1;
            index++;
            count1--;
        }

        // Step 4: Put all 2s
        while (count2 > 0) {
            nums[index] = 2;
            index++;
            count2--;
        }
    }
}
