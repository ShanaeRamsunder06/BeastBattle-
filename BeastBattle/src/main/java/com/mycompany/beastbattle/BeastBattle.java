/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.beastbattle;

/**
 *
 * @author shana
 */
public class BeastBattle {

    // ---------------- Base Class ----------------
    static class Creature {
        protected String name;
        protected int health;
        protected int attackPower;

        public Creature(String name, int health, int attackPower) {
            this.name = name;
            this.health = health;
            this.attackPower = attackPower;
        }

        public void attack(Creature target) {
            System.out.println(name + " attacks " + target.name + " for " + attackPower + " damage!");
            target.takeDamage(attackPower);
        }

        public void takeDamage(int amount) {
            health -= amount;
            System.out.println(name + " takes " + amount + " damage. Health now: " + health);
            if (health <= 0) {
                System.out.println(name + " has been defeated!");
            }
        }

        public void displayInfo() {
            System.out.println("[" + name + "] Health: " + health + " | Attack Power: " + attackPower);
        }
    }

    // ---------------- Subclass Dragon ----------------
    static class Dragon extends Creature {
        private int firePower;

        public Dragon(String name, int health, int attackPower, int firePower) {
            super(name, health, attackPower);
            this.firePower = firePower;
        }

        @Override
        public void attack(Creature target) {
            int totalDamage = attackPower + firePower;
            System.out.println(name + " breathes fire on " + target.name +
                               " for " + totalDamage + " damage!");
            target.takeDamage(totalDamage);
        }

        public void roar() {
            System.out.println(name + " roars mightily! The ground trembles!");
        }

        @Override
        public void displayInfo() {
            super.displayInfo();
            System.out.println("   Fire Power: " + firePower);
        }
    }

    // ---------------- Subclass Phoenix ----------------
    static class Phoenix extends Creature {
        private boolean revived = false;

        public Phoenix(String name, int health, int attackPower) {
            super(name, health, attackPower);
        }

        @Override
        public void takeDamage(int amount) {
            health -= amount;
            if (health <= 0 && !revived) {
                revived = true;
                health = 50; // Revive with some health
                System.out.println(name + " is defeated... but rises from the ashes with 50 health!");
            } else if (health <= 0) {
                System.out.println(name + " has been defeated permanently!");
            } else {
                System.out.println(name + " takes " + amount + " damage. Health now: " + health);
            }
        }
    }

    // ---------------- Main Method ----------------
    public static void main(String[] args) {
        // Create creatures
        Dragon dragon = new Dragon("Smaug", 120, 20, 15);
        Phoenix phoenix = new Phoenix("Fawkes", 80, 18);

        // Display initial info
        System.out.println("=== Beast Battle Begins! ===");
        dragon.displayInfo();
        phoenix.displayInfo();

        System.out.println("\n--- Battle Sequence ---");
        dragon.roar();

        dragon.attack(phoenix);
        phoenix.attack(dragon);

        dragon.attack(phoenix);
        phoenix.attack(dragon);

        dragon.attack(phoenix); // should trigger Phoenix revival

        phoenix.attack(dragon);
        dragon.attack(phoenix);

        // Display final stats
        System.out.println("\n=== Final Creature Stats ===");
        dragon.displayInfo();
        phoenix.displayInfo();
    }
}
