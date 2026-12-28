import java.util.Arrays;
import java.util.List;

public class Superhero implements Comparable<Superhero>{
    private String name;
    private List<String> abilities;

    public Superhero(String name, List<String> abilities) {
        this.name = name;
        this.abilities = abilities;
    }

    @Override
    public String toString() {
        return this.getName() + " " + "(" + abilities.size() + ")";
    }



    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<String> getAbilities() {
        return abilities;
    }

    public void setAbilities(List<String > abilities) {
        this.abilities = abilities;
    }

    @Override
    public int compareTo(Superhero other) {
        return this.getName().compareTo(other.getName());
    }
}
