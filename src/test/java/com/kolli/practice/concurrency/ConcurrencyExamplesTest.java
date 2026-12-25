package com.kolli.practice.concurrency;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.*;
class ConcurrencyExamplesTest{ ConcurrencyExamples e=new ConcurrencyExamples();
 @Test void parallel() throws Exception {assertEquals(Arrays.asList(1,4,9),e.squaresInParallel(Arrays.asList(1,2,3)));}
 @Test void future() throws Exception {assertEquals("Hello, Kolli",e.greetAsync("Kolli").get());}
 @Test void latch() throws Exception {assertEquals(5,e.countWithLatch(5));} }