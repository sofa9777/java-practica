import java.util.Objects;

public class Exhibit implements Comparable<Exhibit> {
    private final String title;
    private final int creationYear;

    public Exhibit(String title, int creationYear) {
        this.title = title;
        this.creationYear = creationYear;
    }

    public String getTitle() {
        return title;
    }

    public int getCreationYear() {
        return creationYear;
    }

    @Override
    public int compareTo(Exhibit other) {
        return Integer.compare(this.creationYear, other.creationYear);
    }

    @Override
    public String toString() {
        return String.format("'%s' (%d г.)", title, creationYear);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (o == null || getClass() != o.getClass())
            return false;
        Exhibit exhibit = (Exhibit) o;
        return creationYear == exhibit.creationYear && Objects.equals(title, exhibit.title);
    }

    @Override
    public int hashCode() {
        return Objects.hash(title, creationYear);
    }
}
