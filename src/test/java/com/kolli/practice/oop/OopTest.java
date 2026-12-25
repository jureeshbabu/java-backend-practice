package com.kolli.practice.oop;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.*;
class OopTest{
 @Test void areas(){assertEquals(12.0,new Rectangle(3,4).area(),0.001); assertTrue(new Circle(1).area()>3.14);}
 @Test void polymorphism(){Shape s=new Rectangle(2,5); assertTrue(s.describe().contains("Rectangle"));}
 @Test void account(){BankAccount a=new BankAccount(100); a.deposit(50); a.withdraw(30); assertEquals(120.0,a.getBalance(),0.001);}
 @Test void overdraw(){assertThrows(IllegalArgumentException.class,()->new BankAccount(10).withdraw(20));} }