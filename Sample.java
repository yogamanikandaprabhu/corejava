package com.demo;


public class Sample {
     
	
	public static void main(String[] args) {

        
    	String name = "yogamanikanda prabhu";
        System.out.println("Enter your full name: " + name);
        
        

        int num = 0;

        for (int i = 0; i < name.length(); i++) {
            char s = name.charAt(i);

            if (s == 'a' || s == 'e' || s == 'i' || s == 'o' || s == 'u') {
                num++;
            }
        }

        System.out.println("Number of vowels in your name: " + num);
    }
}
