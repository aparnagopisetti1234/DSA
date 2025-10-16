package Day2;

import java.sql.SQLOutput;

public class EvenNumbers {

    public static void main(String[] args) {
        int[] nums = {10, 3, 5, 2, 7, 6, 9};
        for(int i=0;i<nums.length;i++){
            if(nums[i]%2==0){
                System.out.print(nums[i]+" ");
            }
        }
    }
}
