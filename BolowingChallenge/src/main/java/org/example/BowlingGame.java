package org.example;

public class BowlingGame {

    public static int calScore(int[] rolls){

        int score = 0;
        int temp =0;

        for(int i =0; i<10; i++){
            if(isStrike(rolls, temp)){
                score += 10 + rolls[temp +1] + rolls[temp +2];
                temp++;
            }else if(isSpare(rolls, temp)){
                score += 10 + rolls[temp +2];
                temp += 2;
            }else{
                score += rolls[temp] + rolls[temp+1];
                temp +=  2;
            }
        }
        return score;
    }

    private static boolean isStrike(int[] rolls, int temp){
        return rolls[temp] == 10;
    }

    private static boolean isSpare(int[] rolls, int temp){
        return rolls[temp] + rolls[temp+1] == 10;
    }

}
