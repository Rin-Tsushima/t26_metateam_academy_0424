package jp.co.metateam.training;

public class Training {
    public static void main(String[] args) {
        // 問1
       int oneYearAgoWeight=10;
       int currentWeight=30;
       int gainedWeight=currentWeight-oneYearAgoWeight;
       System.out.println(gainedWeight);

      
        // 問2

      int n=50;
      int m=3;
      int p=10;
      int remainingCards=n-m*p;
      System.out.println (remainingCards);  

        // 問3

      String[] words = {"book", "pen", "car", "computer"};
       int maxLength = words[0].length();
       int minLength = words[0].length();
       for (int i = 1; i < words.length; i++) {
           if (words[i].length() > maxLength) {
               maxLength = words[i].length();
           }
           if (words[i].length() < minLength) {
               minLength = words[i].length();
           }
       }
       int variation = maxLength - minLength;
       System.out.println(variation);


    }
}
