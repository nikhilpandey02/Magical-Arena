package org.example;

import java.util.Random;

public class Dice {
    public int getRandom()
    {
        return ((int)(Math.random()*6))+1;
    }
}
