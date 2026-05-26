public class Warrior extends GameCharacter {

    public Warrior(
            String name,
            int health,
            Skill skill
    ) {
        super(name, health, skill);
    }

    // clone constructor
    public Warrior(Warrior other) {
        super(other);
    }

    @Override
    public GameCharacter cloneCharacter() {
        return new Warrior(this);
    }
}
