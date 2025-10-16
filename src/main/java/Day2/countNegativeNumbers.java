package Day2;

public class countNegativeNumbers {

    public static void main(String[] args) {

        int[] arr= {2, -6, 4, 8, 1, -9};
        int count=0;
        for(int i=0;i<arr.length;i++){
             if(arr[i]<0){
                 count++;
             }
        }
        System.out.println(count);
    }
}
