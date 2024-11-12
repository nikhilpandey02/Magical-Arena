package org.example;

public class Arena {

    public void startFight(Player Alice,Player bob)
    {
        Dice roll=new Dice();

        Player attacker=Alice.getHealth()< bob.getHealth()?Alice:bob;
        Player defender=Alice.getHealth()> bob.getHealth()?Alice:bob;
        boolean changetheAttacker=false;

        while(Alice.isAlive() && bob.isAlive())
        {
            int attackRoll=roll.getRandom();
            int defenderRoll=roll.getRandom();
            if(changetheAttacker)
            {
                Player temp=attacker;
                attacker=defender;
                defender=temp;

            }

            int totalDamage=attacker.getattackdamage(attackRoll);

            int totaldefend=defender.getdefendStrength(defenderRoll);

            int  netdamanetoDefender=Math.max(0,totalDamage-totaldefend);
            defender.totalDamage(netdamanetoDefender);
            if(!defender.isAlive())
            {
                System.out.println(attacker.getName()+" player win !! ");
                break;
            }
            changetheAttacker=true;


        }
        String defeat=attacker.isAlive()?defender.getName():attacker.getName();
        System.out.println(defeat +" player defeat !!");

    }

}
