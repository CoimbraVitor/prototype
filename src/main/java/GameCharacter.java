public abstract class GameCharacter implements Cloneable {

    protected String name;

    protected int health;

    protected Skill skill;

    public GameCharacter(
            String name,
            int health,
            Skill skill
    ) {
        this.name = name;
        this.health = health;
        this.skill = skill;
    }

    public GameCharacter(GameCharacter other) {
        this.name = other.name;
        this.health = other.health;

        this.skill = new Skill(other.skill);
    }

    public abstract GameCharacter cloneCharacter();

    public String getName() {
        return name;
    }

    public int getHealth() {
        return health;
    }

    public Skill getSkill() {
        return skill;
    }

    public void setName(String name) {
        this.name = name;
    }
}
