package com.java8features;

public class PalindromeSubstrings {

    public static void main(String[] args) {

        String str = "malayalam";

        for (int i = 0; i < str.length(); i++) {

            for (int j = i + 1; j <= str.length(); j++) {

                String sub = str.substring(i, j);

                String rev = "";

                for (int k = sub.length() - 1; k >= 0; k--) {
                    rev = rev + sub.charAt(k);
                }

                if (sub.equals(rev) && sub.length() > 1) {
                    System.out.println(sub);
                }
            }
        }
    }
}
