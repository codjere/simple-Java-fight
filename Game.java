package fight;

class Player {
    String name;
    double health;
    int level;

    Weapon weapon;
    armor armor;

    Player(String name, double health) {
        this.name = name;
        this.health = health;
    }

    void attack(Player Opponent) {
        double attackPower = this.weapon.attackPower;
        System.out.println(this.name + " Attacking " + Opponent.name + " with power " + attackPower);

        Opponent.deffence(attackPower);
    }

    void deffence(Double attackPower) {
        
        double damage;
        if(this.armor.defencePower < attackPower){
            damage = attackPower - this.armor.defencePower;
        }else{
            damage = 0;
        }

        this.health -= damage;
        System.out.println(this.name + " Gets Damage " + damage);

    }

    void equipWeapon(Weapon weapon) {
        this.weapon = weapon;
    }

    void equipArmor(armor armor) {
        this.armor = armor;
    }

    void display() {
        System.out.println("Name : " + this.name);
        System.out.println("Health : " + health + " HP");
        this.weapon.display();
        this.armor.display();
    }
}

class Weapon {
    double attackPower;
    String Name;

    Weapon(double attackPower, String Name) {
        this.attackPower = attackPower;
        this.Name = Name;
    }

    void display() {
        System.out.println("Weapon : " + this.Name + " Power : " + this.attackPower);
    }
}

class armor {
    double defencePower;
    String Name;

    armor(double defencePower, String Name) {
        this.defencePower = defencePower;
        this.Name = Name;
    }

    void display() {
        System.out.println("Armor : " + this.Name + " Defense : " + this.defencePower); 
    }

}

public class Game {
    public static void main(String[] args) {
        Player player1 = new Player("Jere", 100);
        Player player2 = new Player("faith", 50);

        Weapon pedang = new Weapon(15, "pedang");
        Weapon ketapel = new Weapon(12, "Ketapel");
        armor bajubesi = new armor(10, "Baju Besi");
        armor kaos = new armor(5, "Kaos");

        player1.equipWeapon(pedang);
        player1.equipArmor(bajubesi);

        player2.equipWeapon(ketapel);

        player2.equipArmor(kaos);

        player1.display();
        player2.display();

        System.out.println("PERTEMPURAN !!!!!");
        System.out.println("\n Episode - 1\n");
        player1.attack(player2);
        System.out.println("\n Episode - 2 \n");
        player2.attack(player1);

    }
}

// javac fight/Game.java
// java fight.Game