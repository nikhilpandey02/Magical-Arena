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

    public void setDamage(int damage)
    {
        //System.out.println(this.name + " takes " + damage + " damage."); // Debug
        this.health = Math.max(0, this.health - damage);
       // System.out.println(this.name + "'s health is now " + this.health);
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
