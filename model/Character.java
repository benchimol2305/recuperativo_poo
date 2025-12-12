
package model;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Random;

public class Character {
    private final String name;
    private final String classType;
    private int level;
    private int hp;
    private int mp;
    private int str;
    private int agi;
    private int intel;

    public Character(String name, String classType, int level, int hp, int mp, int str, int agi, int intel) {
        this.name = name;
        this.classType = classType;
        this.level = level;
        this.hp = hp;
        this.mp = mp;
        this.str = str;
        this.agi = agi;
        this.intel = intel;
    }

    // crea caracteres random
    public static Character createRandom(String name, String classType, int level, int baseHp, int baseMp) {
        Random r = new Random();
        int str = 5 + r.nextInt(6);     // 5-10
        int agi = 5 + r.nextInt(6);
        int intel = 5 + r.nextInt(6);
        int hp = baseHp + r.nextInt(21); // baseHp .. baseHp+20
        int mp = baseMp + r.nextInt(21);
        // tweak by class
        if ("Guerrero".equals(classType)) { str += 3; hp += 10; }
        if ("Mago".equals(classType)) { intel += 4; mp += 15; }
        if ("Pícaro".equals(classType)) { agi += 4; }
        return new Character(name, classType, Math.max(1, level), hp, mp, str, agi, intel);
    }

    public String getName() { return name; }
    public String getClassType() { return classType; }
    public int getLevel() { return level; }
    public int getHp() { return hp; }
    public int getMp() { return mp; }
    public int getStr() { return str; }
    public int getAgi() { return agi; }
    public int getIntel() { return intel; }

    public void changeHp(int delta) { this.hp = Math.max(0, this.hp + delta); }
    public void changeMp(int delta) { this.mp = Math.max(0, this.mp + delta); }

    public List<Action> getActions() {
        List<Action> actions = new ArrayList<>();

        if ("Guerrero".equals(classType)) {
            actions.add(new Action("Golpe", 0, "damage", 5 + str));
            actions.add(new Action("Carga", 5, "damage", 10 + str));
            actions.add(new Action("Defender", 0, "buff", 0));
        } else if ("Mago".equals(classType)) {
            actions.add(new Action("Bola de Fuego", 8, "damage", 8 + intel));
            actions.add(new Action("Curar", 6, "heal", 6 + intel));
            actions.add(new Action("Descarga", 10, "damage", 12 + intel));
        } else if ("Pícaro".equals(classType)) {
            actions.add(new Action("Puñalada", 0, "damage", 6 + agi));
            actions.add(new Action("Esquivar", 0, "buff", 0));
            actions.add(new Action("Finta", 4, "damage", 9 + agi));
        } else {

            actions.add(new Action("Golpe básico", 0, "damage", 4));
            actions.add(new Action("Recuperar", 3, "heal", 5));
        }
        return actions;
    }

    @Override
    public String toString() {
        return name + " (" + classType + ") Lv." + level;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Character character = (Character) o;
        return Objects.equals(name, character.name) && Objects.equals(classType, character.classType);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, classType);
    }
}
