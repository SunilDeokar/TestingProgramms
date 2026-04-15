public class Array_Sequence {
    public static void main(String[] args) {
        int[] seq = {3, 5, 1, 3, 7, 4, 9,11,2,3};
        for (int i = 0; i < seq.length; i++) {
            {
                for (int j = i + 1; j < seq.length; j++) {
                    if (seq[i] > seq[j]) {
                        int temp=seq[i];
                        seq[i]=seq[j];
                        seq[j]=temp;

                    }

                }
            }

            }
        for (int j = 0; j < seq.length; j++) {
            System.out.println(seq[j]);
        }
    }
}