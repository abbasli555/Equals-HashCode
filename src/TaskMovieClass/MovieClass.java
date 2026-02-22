package TaskMovieClass;

import java.util.Objects;

public class MovieClass {
    private String title;
    private int releaseYear;
    private Rating rating;

    public MovieClass(String title, int releaseYear, Rating rating){
        this.title = title;
        this.releaseYear = releaseYear;
        this.rating = rating;
    }

    public String getTitle(){
        return title;
    }
    public int getReleaseYear(){
        return releaseYear;
    }
    @Override
    public boolean equals(Object obj){
        if (this == obj) return true;

        if (obj == null || getClass() != obj.getClass()) return false;

        MovieClass movieClass = (MovieClass) obj;

        return this.releaseYear == movieClass.releaseYear && this.title == movieClass.title;
    }

    @Override
    public int hashCode() {
        return Objects.hash(title, releaseYear);
    }
}
