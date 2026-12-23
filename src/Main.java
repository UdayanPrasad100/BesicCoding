import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args)  {
        //Find even numbers from a list

        List<Integer> numbers = Arrays.asList(10, 15, 20, 25, 30, 35);
        List<Integer> fffff=numbers.stream().filter(n -> n%2==0).collect(Collectors.toList());
        System.out.println(fffff);

        // Find odd numbers

        List<Integer> number = Arrays.asList(10, 15, 20, 25, 30, 35);
        List<Integer> ggs1s=number.stream().filter(p-> p%2!=0).collect(Collectors.toList());
        System.out.println(ggs1s);

        //Square each number

        List<Integer> square = Arrays.asList(10, 15, 20, 25, 30, 35);

        List<Integer>ss=square.stream().map(n->n*n).collect(Collectors.toList());

        System.out.println(ss);

        //Convert names to uppercases
        List<String> uppercases = Arrays.asList("ABCd", "efgh","iJKL","MNOP");
        List<String> yy=uppercases.stream().map(n->n.toUpperCase()).collect(Collectors.toList());
        System.out.println(yy);

        //Convert name to lowercase
        List<String> lowercase = Arrays.asList("ABCd", "efgh","iJKL","MNOP");
        List<String>abbb=lowercase.stream().map(n->n.toLowerCase()).collect(Collectors.toList());
        System.out.println(abbb);

        //Remove duplicate numbers
        List<Integer> sq = Arrays.asList(10, 10, 20, 25, 10, 35);
        List<Integer> rr=sq.stream().distinct().collect(Collectors.toList());
        System.out.println(rr);

        //Sort numbers ascending
        List<Integer> Sort = Arrays.asList(100, 200, 20, 25, 10, 35);
        List<Integer> dd=Sort.stream().sorted().collect(Collectors.toList());
        System.out.println(dd);

        //Sort numbers desencending
        List<Integer> sorting=Arrays.asList(100, 200, 20, 25, 10, 35);
        List<Integer> uu=sorting.stream().sorted(Comparator.reverseOrder()).collect(Collectors.toList());
        System.out.println(uu);

        //Find maximum number

        List<Integer> maxing= Arrays.asList(200,40,10,30);
        Optional<Integer> maxings=maxing.stream().max(Comparator.naturalOrder());
        System.out.println(maxings.get());

        //Find minimum number
        List<Integer> mins= Arrays.asList(200,40,10,30);
        Optional<Integer> minsings=mins.stream().min(Comparator.naturalOrder());
        System.out.println(minsings.get());

        //Calculate sum of numbers
        List<Integer> max= Arrays.asList(200,40,10,30);
        int sum= max.stream().reduce(0,(a,b)-> a+b);
        System.out.println(sum);

        //Count even numbers

        List<Integer> eve= Arrays.asList(200,40,10,30,55);
        long rrrr=eve.stream().filter(n->n%2==0).count();
        System.out.println(rrrr);

        //Count words starting with A
        List<String> lowerstart = Arrays.asList("ABCd", "efgA","AJKL","MNAP");
        long contain=lowerstart.stream().filter(n->n.startsWith("A")).count();
        System.out.println(contain);

        // Find the second-highest number
        List<Integer> maximum= Arrays.asList(200,40,100,30,55);
        Optional filter= maximum.stream().distinct().sorted(Comparator.reverseOrder()).skip(1).findFirst();
        System.out.println(filter.get());

        //Find the second-lowest number
        List<Integer> lowest= Arrays.asList(200,40,100,30,55);
        Optional low=lowest.stream().distinct().sorted(Comparator.naturalOrder()).skip(1).findFirst();
        System.out.println(low.get());

        //Find duplicate elements
        List<Integer> dupl= Arrays.asList(200,40,100,30,55,55);
        Map<Integer,Long> item= dupl.stream().collect(Collectors
                .groupingBy(n->n, Collectors.counting()));
        item.forEach((key,value)->
        {System.out.println(value>1? key+" duplicate" :key+" not duplicate");});

        //Find frequency of each element
        List<Integer> frequency= Arrays.asList(200,40,100,100,30,55,55);
        Map <Integer,Long>eachElemet=frequency.stream().collect(Collectors.groupingBy(p->p, Collectors.counting() ));
        eachElemet.forEach((k,v)->{
            System.out.println(k+"occurrence"+v);
        });

        //Find the first non-repeated character
        String str="Programming";
        str.chars().mapToObj(c-> (char) c)
                .filter(c-> str.indexOf(c)== str.lastIndexOf(c))
                .findFirst()
                .ifPresent(System.out::println);

        //Find the first repeated character

        str.chars().mapToObj(c-> (char) c)
                .filter(c-> str.indexOf(c)!= str.lastIndexOf(c))
                .findFirst()
                .ifPresent(System.out::println);

        //Find top 3 highest numbers

        List<Integer> list= Arrays.asList(30,23,43,400,3,50);
        List<Integer> list1=list.stream().sorted(Comparator.reverseOrder()).limit(3).collect(Collectors.toList());
        System.out.println(list1);

        //Merge two lists and remove duplicates
        List<Integer> value=Arrays.asList(30,400,3,50);
        List<Integer> lis= Arrays.asList(30,23,43,400,3,50);

        List<Integer> ster=Stream.concat(value.stream(),lis.stream()).sorted(Comparator.reverseOrder()).distinct().collect(Collectors.toList());
        System.out.println(ster);





    }
}