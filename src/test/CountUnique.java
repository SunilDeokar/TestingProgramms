package test;

import java.sql.SQLOutput;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class CountUnique {
    public static void main(String[] args) {

        ArrayList<String> Names= new ArrayList<>();
        Names.add("Sunil");
        Names.add("Ranjeeta");
        Names.add("Dny");
        Names.add("Madhav");
        Names.add("Sunita");
        Names.add("Sumit");
        int count=0;

        for(int i=0;i<Names.size();i++){
            String Starts=Names.get(i);
            if(Starts.startsWith("S")){
                System.out.println(Starts);
                count++;
            }

        }
        System.out.println(count);


        //Long S=Names.stream().filter(s -> s.startsWith("S")).count();
        //System.out.println(S);
        //Names.stream().filter(s -> s.endsWith("a")).sorted().forEach(s -> System.out.println(s));
      //Names.stream().filter(s -> s.endsWith("a")).sorted().map(s -> s.toUpperCase()).forEach(s -> System.out.println(s));

      ArrayList<Integer> values=new ArrayList<>();;
        values.add(1);
        List<Integer> list=Stream.of(2,3,1,3,4,5,5,6,4,8,9,2,1).distinct().sorted().collect(Collectors.toList());
        System.out.println(list);


    }
}
