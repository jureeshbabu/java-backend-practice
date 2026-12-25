package com.kolli.practice.problems;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.*;
class CodingProblemsTest{ CodingProblems p=new CodingProblems();
 @Test void palindrome(){assertTrue(p.isPalindrome("Racecar")); assertFalse(p.isPalindrome("java"));}
 @Test void twoSum(){assertArrayEquals(new int[]{0,1},p.twoSum(new int[]{2,7,11},9));}
 @Test void fib(){assertEquals(55,p.fibonacci(10));}
 @Test void misc(){assertEquals("world hello",p.reverseWords("hello world")); assertTrue(p.isAnagram("listen","silent")); assertEquals(8,p.secondLargest(new int[]{3,9,8,1}));} }