package basic.abstractandinterface;

public abstract class Movie {
    public String name;

    public abstract void setMovieName(String movieName);

    public String getMovieName(){
        return  this.name;
    }
}
