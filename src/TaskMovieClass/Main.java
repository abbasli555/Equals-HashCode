package TaskMovieClass;

public class Main {
    public static void main(String[] args){
        MovieClass movieClass = new MovieClass("@@@@", 2010,Rating.R);
        MovieClass movieClass1 = new MovieClass("@@@@",2010, Rating.PG);
        MovieClass movieClass2 = new MovieClass("####", 2009, Rating.NC17);

        System.out.println(movieClass.equals(movieClass1));
        System.out.println(movieClass.hashCode());
        System.out.println(movieClass1.hashCode());
    }
}
