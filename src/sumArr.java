import java.util.Arrays;

public class sumArr {

        public static void main(String[] args) {
        int a []={19,16,14,13,12,11,10};
        int sum=0;
        for (int i=0;i<a.length;i++){
            sum=sum+a[i];
        }
        System.out.println(sum);
        for(int value:a){
                sum=sum+value;
        }
                System.out.println("Sum="+sum);
        int even=0;
        int odd=0;

        for(int i=0;i<a.length;i++){
                if(a[i] % 2 == 0){
                        even=even+1;
                }
                else {
                        odd=odd+1;
                }

        }
                System.out.println("Even Numbers are:"+even);
                System.out.println(("Odd Numbers are:"+odd));
                Arrays.sort(a);
                Arrays.parallelSort(a);
                System.out.println(Arrays.toString(a));

                for(int i=0;i<a.length;i++){
                        for(int j=0;j<a.length-1;j++){
                                if(a[j]>a[j+1]){
                                        int temp=a[j];
                                        a[j]=a[j+1];
                                        a[j+1]=temp;
                                }

                        }
                }
                System.out.println(Arrays.toString(a));

            String S= "Java Programming       Language";

            int count=0;
            for(int i=0;i<S.length();i++ ){
                if(S.charAt(i)==('p')){
                    count++;
                }
            }
            System.out.print(count);
        }
}
