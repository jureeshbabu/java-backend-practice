package com.kolli.practice.exceptions;
public class AgeValidator {
    public void validate(int age) throws InvalidAgeException { if(age<0||age>150) throw new InvalidAgeException("Invalid age: "+age); }
    public int parseAge(String s){ try{ return Integer.parseInt(s.trim()); } catch(NumberFormatException e){ throw new IllegalArgumentException("Age must be a number: "+s,e); } finally { /* resource cleanup would go here */ } }
}
