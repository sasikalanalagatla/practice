package com.example.demo;

public class IsSubsequence {
    public static boolean isSubsequence(String s, String t) {
        if(s.isEmpty()){
            return true;
        }
        int count=0;
        int j=0;
        for(int i=0;i<t.length();i++){
            if(j < s.length() && t.charAt(i)==s.charAt(j)){
                count++;
                j++;
            }
        }
        return s.length()==count;
    }
}
