package org.example.lambda;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class StreamsExamples {

    public static void main(String... arg){
        //findDuplicates("kalakalappu");
        findDuplicatesWithPresenceCount("kalakalappu");
    }

    public static void findDuplicates(String input){
        List<String> inputList= Arrays.stream(input.split("")).toList();
        List<String> resultList= inputList.stream().collect(Collectors.groupingBy(ch->ch,Collectors.counting())).entrySet().stream().filter(ch->ch.getValue()>0).map(ou->ou.getKey()).collect(Collectors.toList());
        resultList.stream().forEach(System.out::println);
    }

    public static void findDuplicatesWithPresenceCount(String input){
        List<String> inputList= Arrays.stream(input.split("")).toList();
        Map<String,Long> resultList= inputList.stream().collect(Collectors.groupingBy(ch->ch,Collectors.counting())).entrySet().stream().filter(ch->ch.getValue()>0).collect(Collectors.toMap(Map.Entry::getKey,Map.Entry::getValue));
        System.out.println("Result:"+ resultList);
    }
}
