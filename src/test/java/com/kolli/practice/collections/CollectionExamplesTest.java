package com.kolli.practice.collections;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.*;
class CollectionExamplesTest{ CollectionExamples e=new CollectionExamples();
 @Test void uniqueSorted(){assertEquals(Arrays.asList("a","b","c"),e.uniqueSorted(Arrays.asList("c","a","b","a")));}
 @Test void freq(){assertEquals(Integer.valueOf(2),e.wordFrequency(Arrays.asList("java","sql","java")).get("java"));}
 @Test void firstNonRepeated(){assertEquals("w",e.firstNonRepeated("swiss"));}
 @Test void queueOrder(){assertEquals("a",e.taskQueue("a","b").poll());} }