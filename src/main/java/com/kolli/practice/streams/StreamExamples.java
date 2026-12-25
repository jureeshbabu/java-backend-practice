package com.kolli.practice.streams;
import java.util.*;
import java.util.stream.Collectors;
public class StreamExamples {
    public List<Integer> evenSquares(List<Integer> in){ return in.stream().filter(n->n%2==0).map(n->n*n).collect(Collectors.toList()); }
    public Map<Integer,List<String>> groupByLength(List<String> in){ return in.stream().collect(Collectors.groupingBy(String::length)); }
    public Optional<Integer> max(List<Integer> in){ return in.stream().max(Integer::compareTo); }
    public String joinUpper(List<String> in){ return in.stream().map(String::toUpperCase).collect(Collectors.joining(", ")); }
    public long countStartingWith(List<String> in,String prefix){ return in.stream().filter(s->s.startsWith(prefix)).count(); }
}
