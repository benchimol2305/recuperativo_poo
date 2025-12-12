
package model;

public class Action {
    private final String name;
    private final int cost;
    private final String type;
    private final int power;

    public Action(String name, int cost, String type, int power) {
        this.name = name;
        this.cost = cost;
        this.type = type;
        this.power = power;
    }

    public String getName() { return name; }
    public int getCost() { return cost; }
    public String getType() { return type; }
    public int getPower() { return power; }

    // Ejecuta la accion y retorna un mensaje explicando el resultado
    public String execute(Character actor, Character target) {
        StringBuilder sb = new StringBuilder();
        sb.append(actor.getName()).append(" usa ").append(name);
        if (cost > 0) {
            sb.append(" (gasta ").append(cost).append(" MP)");
        }
        sb.append(". ");
        // comprobar MP
        if (cost > actor.getMp()) {
            sb.append("Pero no tiene suficiente MP.");
            return sb.toString();
        }
        // restar MP
        actor.changeMp(-cost);

        switch (type) {
            case "damage":
                int dmg = power;
                target.changeHp(-dmg);
                sb.append("Inflige ").append(dmg).append(" daño a ").append(target.getName())
                        .append(". HP restante: ").append(target.getHp()).append(".");
                break;
            case "heal":
                int heal = power;
                target.changeHp(heal);
                sb.append("Cura ").append(heal).append(" a ").append(target.getName())
                        .append(". HP ahora: ").append(target.getHp()).append(".");
                break;
            case "buff":
                sb.append("Efecto de buff aplicado (simulado).");
                break;
            default:
                sb.append("Acción indefinida.");
        }
        return sb.toString();
    }

    @Override
    public String toString() {
        return name + " (coste " + cost + " MP)";
    }
}
