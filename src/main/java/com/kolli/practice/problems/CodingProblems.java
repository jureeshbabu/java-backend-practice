package com.kolli.practice.problems;
import java.util.*;
public class CodingProblems {
    public boolean isPalindrome(String s){ String t=s.replaceAll("[^A-Za-z0-9]","").toLowerCase(); return t.equals(new StringBuilder(t).reverse().toString()); }
    public int[] twoSum(int[] nums,int target){ Map<Integer,Integer> seen=new HashMap<Integer,Integer>(); for(int i=0;i<nums.length;i++){ Integer j=seen.get(target-nums[i]); if(j!=null) return new int[]{j,i}; seen.put(nums[i],i);} return new int[0]; }
    public int fibonacci(int n){ if(n<0) throw new IllegalArgumentException("n"); int a=0,b=1; for(int i=0;i<n;i++){int t=a+b;a=b;b=t;} return a; }
    public String reverseWords(String s){ String[] p=s.trim().split("\\s+"); Collections.reverse(Arrays.asList(p)); return String.join(" ",p); }
    public boolean isAnagram(String a,String b){ char[] x=a.toLowerCase().toCharArray(),y=b.toLowerCase().toCharArray(); Arrays.sort(x);Arrays.sort(y); return Arrays.equals(x,y); }
    public int secondLargest(int[] nums){ int max=Integer.MIN_VALUE,second=Integer.MIN_VALUE; for(int n:nums){ if(n>max){second=max;max=n;} else if(n>second&&n<max) second=n; } return second; }
}
