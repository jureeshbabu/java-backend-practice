package com.kolli.practice.collections;
import java.util.*;
public class CollectionExamples {
    public List<String> uniqueSorted(List<String> in){ return new ArrayList<String>(new TreeSet<String>(in)); }
    public Map<String,Integer> wordFrequency(List<String> words){ Map<String,Integer> m=new HashMap<String,Integer>(); for(String w:words){ Integer c=m.get(w); m.put(w,c==null?1:c+1);} return m; }
    public String firstNonRepeated(String s){ Map<Character,Integer> m=new LinkedHashMap<Character,Integer>(); for(char c:s.toCharArray()){Integer v=m.get(c); m.put(c,v==null?1:v+1);} for(Map.Entry<Character,Integer> e:m.entrySet()) if(e.getValue()==1) return String.valueOf(e.getKey()); return null; }
    public Queue<String> taskQueue(String... tasks){ Queue<String> q=new ArrayDeque<String>(); Collections.addAll(q,tasks); return q; }
}
