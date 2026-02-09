package org.example;

public class Main {

    public static void main(String[] args) {

        int[] game = {10,10,10,10,10,10,10,10,10,10,10,10};
        System.out.println("Total score (Perfect game) : " + BowlingGame.calScore(game));

        int[] game1 = {1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1};
        System.out.println("Total score (An all one game (20 times 1 pin)) : " +  BowlingGame.calScore(game1));

        int[] game2 = {0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0};
        System.out.println("Total score (A gutter game (20 times 0 pin)) : " +  BowlingGame.calScore(game2));
    }


}