// package Movie_Rating_Analyzer;

public class Movie {
    int movieId;
    String movieName;
    String genre;
    String director;
    double rating;
    int totalVotes;

    public Movie(int movieId, String movieName, String genre, String director, double rating, int totalVotes) {
        this.movieId = movieId;
        this.movieName = movieName;
        this.genre = genre;
        this.director = director;
        this.rating = rating;
        this.totalVotes = totalVotes;
    }

    @Override
    public String toString() {
        return "Movie [movieId=" + movieId + ", movieName=" + movieName + ", genre=" + genre + ", director=" + director
                + ", rating=" + rating + ", totalVotes=" + totalVotes + "]";
    }

}
