import java.util.ArrayList;

public class Array_List {
    public static void main(String[] args) {
        ArrayList<Integer> marks =new ArrayList<>(10);
        marks.add(1);
        marks.add(2);
        marks.add(3);
        marks.add(4);
        marks.add(5);
        marks.add(0,6);
       // marks.clear();

        for(int i=0;i<marks.size(); i++){
            System.out.println(marks.get(i));
        }
        System.out.println(marks.contains(8));
        System.out.println(marks.size());
        System.out.println(marks.get(1));
        //System.out.println(marks.);
        System.out.println(marks.getFirst());
    }
}
