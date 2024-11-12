package org.example;

public class Main {
    public static void main(String[] args) {
        Player Alice =new Player("Alice",50,5,10);
        Player bob=new Player("Bob",100,10,5);
       Arena arena=new  Arena();
       arena.startFight(Alice,bob);
        System.out.println("GAME OVER");
    }
}