package model;

public class Controller {

    private Pokemon pokemon;

    public Controller() {
        // El constructor no necesita argumentos.
    }

    public void createPokemon(String name, String abilityName) {
        Ability ability = new Ability(abilityName); // Crea un objeto Ability
        this.pokemon = new Pokemon(name, ability);
    }

    public Pokemon getPokemon() {
        return pokemon;
    }
}

