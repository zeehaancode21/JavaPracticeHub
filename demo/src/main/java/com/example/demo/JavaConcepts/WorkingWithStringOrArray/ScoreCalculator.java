package com.example.demo.JavaConcepts.WorkingWithStringOrArray;
public class ScoreCalculator {
    public static void main(String[] args) {
        boolean gameover = true;
        int score = 800;
        int levelcomplet = 5;
        int bonus = 100;
        if (gameover) {
            int finalscore = score + (levelcomplet * bonus);
            finalscore += 1000;
            int a = getbonus(false, 10000, 8, bonus);
            System.out.println(a);
            getbonus(true, 800, 6, 300);
            getbonus(true, 4000, 5, 800);
            System.out.println(finalscore);
        }
    }
     public static int getbonus(boolean gameover, int score, int levelcomplet, int bonus) {

        if (gameover) {
            int finalscore = score + (levelcomplet * bonus);
            System.out.println(finalscore);
            return finalscore;
        } else {
            return -1;
        }
    }
}
