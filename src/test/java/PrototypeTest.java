import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;


public class PrototypeTest {

    @Test
    void shouldCloneCharacterCorrectly() {

        Warrior original =
                new Warrior(
                        "Knight",
                        100,
                        new Skill("Sword Attack")
                );

        Warrior clone =
                (Warrior) original.cloneCharacter();

        assertNotSame(original, clone);

        assertEquals(
                original.getName(),
                clone.getName()
        );

        assertEquals(
                original.getHealth(),
                clone.getHealth()
        );

        assertEquals(
                original.getSkill().getName(),
                clone.getSkill().getName()
        );
    }

    @Test
    void shouldCreateDeepCopyOfSkill() {

        Warrior original =
                new Warrior(
                        "Knight",
                        100,
                        new Skill("Sword Attack")
                );

        Warrior clone =
                (Warrior) original.cloneCharacter();

        clone.getSkill().setName("Fire Attack");

        assertEquals(
                "Sword Attack",
                original.getSkill().getName()
        );

        assertEquals(
                "Fire Attack",
                clone.getSkill().getName()
        );
    }

    @Test
    void shouldAllowChangingCloneWithoutAffectingOriginal() {

        Warrior original =
                new Warrior(
                        "Knight",
                        100,
                        new Skill("Sword Attack")
                );

        Warrior clone =
                (Warrior) original.cloneCharacter();

        clone.setName("Clone Warrior");

        assertEquals(
                "Knight",
                original.getName()
        );

        assertEquals(
                "Clone Warrior",
                clone.getName()
        );
    }
}
