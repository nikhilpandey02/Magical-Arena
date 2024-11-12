package org.example;

public class Player {

    private String name;
    private  int health;
    private int strength;
    private int attack;

    public Player(String name,int health,int strength,int attack)
    {
        this.name=name;
        this.health=health;
        this.strength=strength;
        this.attack=attack;
    }

    public String getName() {
        return name;
    }

    public int getAttack() {
        return attack;
    }

    public int getHealth() {
        return health;
    }

    public boolean isAlive()
    {
        return this.health>0;
    }

    public void totalDamage(int damage)
    {
        this.health=Math.max(0,this.health-damage);
    }
    public int getattackdamage(int rollfaceNumber)
    {
        return this.attack*rollfaceNumber;
    }

    public int getdefendStrength(int rollfaceNumber)
    {
        return this.strength*rollfaceNumber;
    }



}
