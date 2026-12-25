package com.kolli.practice.exceptions;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.*;
class AgeValidatorTest{ AgeValidator v=new AgeValidator();
 @Test void valid() throws Exception {v.validate(25);}
 @Test void invalid(){assertThrows(InvalidAgeException.class,()->v.validate(-1));}
 @Test void parse(){assertEquals(30,v.parseAge(" 30 ")); assertThrows(IllegalArgumentException.class,()->v.parseAge("abc"));} }