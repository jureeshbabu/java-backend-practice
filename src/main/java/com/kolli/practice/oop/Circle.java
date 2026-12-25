package com.kolli.practice.oop;
public class Circle extends Shape { private final double radius; public Circle(double r){ if(r<0) throw new IllegalArgumentException("radius must be >= 0"); this.radius=r; } public double area(){ return Math.PI*radius*radius; } }
