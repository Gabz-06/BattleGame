/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BattleGame;

/**
 *
 * @author Gabriel
 */
public class Character {

    private String nombre;
    private int hp;
    private int sp;
    private int heals;
    private boolean defending;
    private int heavyStrikes;

    public Character(String nombre) {
        this.nombre = nombre;
        this.hp = 200;
        this.sp = 100;
        this.heals = 2;
        this.defending = false;
        this.heavyStrikes = 4;
    }

    public String getNombre() {
        return nombre;
    }

    public int getHp() {
        return hp;
    }
    
    public int getSp() {
        return sp;
    }
    
    public int getHeals() {
        return heals;
    }
    
    public int getHeavyStrikes() {
        return heavyStrikes;
    }

    public void takeDamage(int damage) {
        hp -= damage;
        
        if(hp<0){
            hp=0;
        }
    }

    public void heal() {
        if(heals>0){
            hp += 50;

            if(hp>200) {
                hp = 200;
            }

            heals--;
        }
    }
    
    public void useSp(int usedSp) {
        sp -= usedSp;
    }
    
    public void useHeavyStrike() {
        heavyStrikes--;
    }

    public boolean isDefending() {
        return defending;
    }

    public void setDefending(boolean defending) {
        this.defending = defending;
    }
}