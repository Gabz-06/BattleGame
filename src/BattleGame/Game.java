/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BattleGame;

import java.util.Random;
import java.util.Scanner;

/**
 *
 * @author Gabriel
 */
public class Game {

    private Character player;
    private Character npc;
    private Scanner input;
    private Random random;

    public Game() {
        player = new Character("Gabo");
        npc = new Character("NPC");
        input = new Scanner(System.in);
        random = new Random();
    }
    
    private void resetGame() {
        player = new Character("Gabo");
        npc = new Character("NPC");
    }
    
    private boolean rematch() {
        
        String option;
        
        do {
            System.out.println("\nRematch? (Y/N): ");
            option = input.next();
            
            if (option.equalsIgnoreCase("Y")) {
                resetGame();
                return true;
            } 
            
            if (option.equalsIgnoreCase("N")) {
                return false;
            }
            
            System.out.println("Invalid choice. Please select a valid option.");
        }while (true);
    }

    public void start() {

        boolean playing = true;
        
        while (playing) {
            
            while (player.getHp() > 0 && npc.getHp() > 0) {

                player.setDefending(false);

                showStats();

                playerTurn();

                npc.setDefending(false);

                if (npc.getHp() <= 0) {
                    System.out.println("NPC faints! The battle is won!");
                    break;
                }

                NPCturn();

                if (player.getHp() <= 0) {
                    System.out.println(player.getNombre()+" faints! Game Over.");
                }
            }
            playing = rematch();
        }
    }

    private void showStats() {
        System.out.println("\n------- BATTLE -------");
        System.out.println(player.getNombre()+" HP: " + player.getHp() + "/200");
        System.out.println("     SP: " + player.getSp() + "/100");
        System.out.println("NPC HP: " + npc.getHp() + "/200");
        System.out.println("Heals left: " + player.getHeals());
        System.out.println("=======================");
    }

    private void playerTurn() {

        boolean opcionValida = false;

        while (!opcionValida) {

            System.out.println("\nChoose your action:");
            System.out.println("1. Basic Attack");
            if (player.getSp() >= 20) {
                System.out.println("2. Special Attack       (SP: "+player.getSp()+" | Costs 20)");
            } else {
                System.out.println("2. Special Attack       (unavailable - not enough SP)");
            }
            System.out.println("3. Defend");
            if (player.getHeals() > 0) {
                System.out.println("4. Heal                 (Uses left: "+player.getHeals()+")");
            } else {
                System.out.println("4. Heal                 (unavailable - no heals left)");
            }
            System.out.println("5. Flee");
            System.out.print("\n> ");

            int opcion = input.nextInt();

            switch(opcion) {

                case 1:
                    basicAttack(player, npc);
                    opcionValida = true;
                    break;
                case 2:
                    if (player.getSp() >= 20) {
                        specialAttack();
                        opcionValida = true;
                    } else {
                        System.out.println("Not enough SP. Choose again.");
                    }
                    break;
                case 3:
                    player.setDefending(true);
                    System.out.println(player.getNombre()+" defends!");
                    opcionValida = true;
                    break;
                case 4:
                    if (player.getHeals() > 0) {
                        player.heal();
                        System.out.println(player.getNombre()+" heals 50 HP!");
                        opcionValida = true;
                    } else {
                        System.out.println("You don't have heals left. Choose again.");
                    }
                    break;
                case 5:
                    System.out.println(player.getNombre()+" flees!");
                    System.exit(0);
                    break;
                default:
                    System.out.println("Invalid choice. Please select a valid option.");
            }
        }
    }
    
    private void NPCturn() {
        int move;

        if (npc.getHp() <= 100 && npc.getHeals() > 0 && npc.getHeavyStrikes() > 0) {
            move = random.nextInt(4) + 1;
        } else if (npc.getHeavyStrikes() > 0) {
            move = random.nextInt(3) + 1;
        } else if (npc.getHp() <= 100 && npc.getHeals() > 0) {
            move = random.nextInt(3) + 1;
        } else {
            move = random.nextInt(2) + 1;
        }
        
        if (move == 1) {
            int damage = random.nextInt(16) + 5;

            if (player.isDefending()) {
                damage = damage/2;
            }

            player.takeDamage(damage);

            System.out.println("NPC strikes! "+ player.getNombre() +" receives " + damage + " damage!");
            
        } else if (move == 2) {
            npc.setDefending(true);
            System.out.println("NPC braces for impact!");
            
        } else if (move == 3 && npc.getHeavyStrikes() > 0) {
            int damage = 35;
            
            if (player.isDefending()) {
                damage = damage/2;
            }
            
            player.takeDamage(damage);
            npc.useHeavyStrike();
            
            System.out.println("NPC uses heavy strike! "+ player.getNombre() +" receives " + damage + " damage!");
            
        } else if (move == 4 || move == 3) {
            npc.heal();
            
            System.out.println("NPC recovers 50 HP!");
        }
    }

    private void basicAttack(Character atacante, Character enemigo) {
        int damage = random.nextInt(21) + 5;

        if (enemigo.isDefending()) {
            damage = damage/2;
        }

        enemigo.takeDamage(damage);

        System.out.println(atacante.getNombre() + " attacks! It did " + damage + " damage!");
    }
    
    private void specialAttack() {
        player.useSp(20);
        
        boolean hit = random.nextBoolean();
        
        if (hit) {
            int damage = 50;
            
            if (npc.isDefending()) {
                damage = damage/2;
            }
            
            npc.takeDamage(damage);
            System.out.println(player.getNombre()+" used special attack! It did " + damage + " damage!");
        } else {
            System.out.println(player.getNombre()+" used special attack! But it failed.");
        }
    }
       
}

