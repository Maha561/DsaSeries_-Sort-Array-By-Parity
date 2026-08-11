class Solution {
    public int[] sortArrayByParity(int[] nums) {
        
        // modify the given array to reduce sc 

        int left =0;
        int right = nums.length-1;

        while(left<right){
            
            if(nums[left]%2==0 ){

                left++;
                continue;

            }

            if(nums[right]%2 !=0){

                right--;
                continue;
            }

            // left = odd, right = even

            int temp =nums[right];
            nums[right]=nums[left];
            nums[left]= temp;




        }

        return nums;


    }
}

*/ Sort Array By Parity

  https://leetcode.com/problems/sort-array-by-parity/description/

Pattern: Two Pointers + In-place Swapping

Goal: Move all even numbers to the left and odd numbers to the right.

Logic:

left starts from 0
right starts from n-1
If nums[left] is even → left++
If nums[right] is odd → right--
If left has odd and right has even → swap them
After swapping → move both pointers

Important: Modify the given array itself, so no extra result array is needed.

TC: O(n)
SC: O(1)

Core memory line:

Left skips even, right skips odd, then swap odd-left with even-right. 🔥*/
