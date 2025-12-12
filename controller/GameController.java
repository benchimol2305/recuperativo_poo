
package controller;

import model.Action;
import model.Character;

import java.util.ArrayList;
import java.util.List;

public class GameController {
    private final List<Character> roster = new ArrayList<>();

    public void addCharacter(Character c) {
        roster.add(c);
    }

    public List<Character> getRoster() {
        return new ArrayList<>(roster);
    }

    public String performAction(Character actor, Action action, Character target) {
        if (actor == null || action == null || target == null) {
            return "Falta actor, acción o objetivo.";
        }
        return action.execute(actor, target);
    }
}
