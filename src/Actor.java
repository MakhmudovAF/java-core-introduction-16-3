import java.util.Objects;

public class Actor {
    String firstName;
    String lastName;

    Actor(String firstName, String lastName) {
        this.firstName = firstName;
        this.lastName = lastName;
    }

    @Override
    public boolean equals(Object object) {
        if (this == object) return true;
        if (object == null || object.getClass() != this.getClass()) return false;
        Actor otherActor = (Actor) object;
        return Objects.equals(firstName, otherActor.firstName) && Objects.equals(lastName, otherActor.lastName);
    }

    @Override
    public int hashCode() {
        return Objects.hash(firstName, lastName);
    }
}