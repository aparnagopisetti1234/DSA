package Day2;

public class smallestNumber {

    public static void main(String[] args) {
         int[] num={2, -6, 4, 8, 1, -9};
         int small=Integer.MAX_VALUE;
         for(int i=0;i<num.length;i++){
             if(num[i]<small){
                 small=num[i];
             }
         }
        System.out.println(small);
    }
}
