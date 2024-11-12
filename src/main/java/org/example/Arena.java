package org.example;

public class Arena {

    public void startFight(Player Alice,Player bob)
    {
        Dice roll=new Dice();

        Player attacker=Alice.getHealth()< bob.getHealth()?Alice:bob;
        Player defender=Alice.getHealth()> bob.getHealth()?Alice:bob;
        boolean changetheAttacker=true;

        while(Alice.isAlive() && bob.isAlive())
        {
            int attackRoll=roll.getRandom();
            int defenderRoll=roll.getRandom();
            if(changetheAttacker)
            {
                Player temp=
            }

        }

    }

}
