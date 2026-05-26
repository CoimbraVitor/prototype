public class Skill {

    private String name;

    public Skill(String name) {
        this.name = name;
    }

    public Skill(Skill other) {
        this.name = other.name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}