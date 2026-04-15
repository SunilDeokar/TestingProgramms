package test;

import java.util.ArrayList;

public class uniqueNumber {
    public static void main(String[] args) {
        int[] arr={2,4,9,6,8,4,8,2,2,6,6,7};
        ArrayList<Integer> AL=new ArrayList<>();
        for(int i=0;i<arr.length;i++){
            int k=0;
            if(!AL.contains(arr[i])){
                AL.add(arr[i]);
                k++;
                for(int j=i+1;j<arr.length;j++){
                    if(arr[i]==arr[j]){
                        k++;
                    }
            }
                System.out.println("Index "+arr[i]+ " is present is Array "+k+ " times");
                //System.out.println(k);

            }
            if(k==1){
                System.out.println("Unique integer from array is "+arr[i]);
            }

        }

   }
}
