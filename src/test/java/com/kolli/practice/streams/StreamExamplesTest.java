package com.kolli.practice.streams;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.*;
class StreamExamplesTest{ StreamExamples e=new StreamExamples();
 @Test void evenSquares(){assertEquals(Arrays.asList(4,16),e.evenSquares(Arrays.asList(1,2,3,4)));}
 @Test void group(){assertEquals(2,e.groupByLength(Arrays.asList("a","bb","cc")).get(2).size());}
 @Test void maxAndJoin(){assertEquals(Integer.valueOf(9),e.max(Arrays.asList(3,9,5)).get()); assertEquals("A, B",e.joinUpper(Arrays.asList("a","b")));}
 @Test void count(){assertEquals(2L,e.countStartingWith(Arrays.asList("spring","sql","java"),"s"));} }