package model;

public class Pokemon {

    private String name;
    private Ability ability; // Ahora la habilidad es un objeto de la clase Ability

    public Pokemon(String name, Ability ability) {
        this.name = name;
        this.ability = ability;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Ability getAbility() {
        return ability;
    }

    public void setAbility(Ability ability) {
        this.ability = ability;
    }
}