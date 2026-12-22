// package Movie_Rating_Analyzer;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

public class Movie_Rating_Analyzer {
    public static void main(String[] args) {
        ArrayList<Movie> movies = new ArrayList<>();

        movies.add(new Movie(101, "Inception", "Sci-Fi", "Christopher Nolan", 8.8, 950));
        movies.add(new Movie(102, "Titanic", "Romance", "James Cameron", 7.9, 800));
        movies.add(new Movie(103, "Interstellar", "Sci-Fi", "Christopher Nolan", 8.6, 900));
        movies.add(new Movie(104, "The Dark Knight", "Action", "Christopher Nolan", 9.0, 1200));
        movies.add(new Movie(105, "Avatar", "Action", "James Cameron", 7.8, 1100));
        movies.add(new Movie(106, "Joker", "Drama", "Todd Phillips", 8.4, 850));
        movies.add(new Movie(107, "The Notebook", "Romance", "Nick Cassavetes", 7.8, 600));
        movies.add(new Movie(108, "Gladiator", "Action", "Ridley Scott", 8.5, 1000));
        movies.add(new Movie(109, "The Martian", "Sci-Fi", "Ridley Scott", 8.0, 750));
        movies.add(new Movie(110, "Forrest Gump", "Drama", "Robert Zemeckis", 8.8, 1300));

        // 1. Display all movie details.
        System.out.println("\nDisplay all movie details.");
        for (Movie mov : movies) {
            System.out.println(mov);
        }


        // 2. Store movie names and ratings in a HashMap.
        HashMap<String, Double> nameRating = new HashMap<>();
        for (Movie mov : movies) {
            nameRating.put(mov.movieName, mov.rating);
        }

        System.out.println("\nStore movie names and ratings");
        for (Map.Entry<String, Double> entry : nameRating.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }


        // 3. Display movies having a rating greater than 8.5.
        System.out.println("\nDisplay movies having a rating greater than 8.5.");
        for (Movie mov : movies) {
            if (mov.rating > 8.5) {
                System.out.println(mov);
            }
        }


        // 4. Calculate the average rating of all movies.
        double totalRating = 0;
        for (Movie mov : movies) {
            totalRating += mov.rating;
        }
        double avgRating = totalRating / movies.size();
        System.out.println("\nAverage rating of all movies are " + avgRating);
        

        // 5. Find the highest-rated movie.
        double highestRated = Integer.MIN_VALUE;
        String highRatedMovieName = "";
        for (Movie mov : movies) {
            if (mov.rating > highestRated) {
                highestRated = mov.rating;
                highRatedMovieName = mov.movieName;
            }
        }
        System.out.println("\nHighest Rated Movie Name : " + highRatedMovieName);
        System.out.println("Highest Rating is : " + highestRated);

        
        // 6. Count movies in each genre using HashMap.
        HashMap<String, Integer> movieGenre = new HashMap<>();
        for (Movie mov : movies) {
            movieGenre.put(
                mov.genre, 
                movieGenre.getOrDefault(mov.genre, 0) + 1
            );
        }

        System.out.println("\nCount movies in each genre");
        for (Map.Entry<String, Integer> entry : movieGenre.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }


        // 7. Calculate the average rating for each genre.
        HashMap<String, Double> averageRating = new HashMap<>();
        HashMap<String, Integer> genreCount = new HashMap<>();
        
        for (Movie mov : movies) {
            averageRating.put(
                mov.genre, 
                averageRating.getOrDefault(mov.genre, 0.0) + mov.rating
            );

            genreCount.put(
                mov.genre, 
                genreCount.getOrDefault(mov.genre, 0) + 1
            );
        }

        System.out.println("\nAverage Rating of Each Genre:");
        for (Map.Entry<String, Double> entry : averageRating.entrySet()) {
            double avgGenre = entry.getValue() / genreCount.get(entry.getKey());
            System.out.println(entry.getKey() + " : " + avgGenre);
        }


        // 8. Find the genre having the highest average rating.
        
        double highestAvg = Double.MIN_VALUE;
        String AvgHighName = "";
        for (Map.Entry<String, Double> entry : averageRating.entrySet()) { 
            double highestGenreAvg = entry.getValue() / genreCount.get(entry.getKey());
            if (highestGenreAvg > highestAvg) {
                highestAvg = highestGenreAvg;
                AvgHighName = entry.getKey();
            }
        }
        System.out.println("\nGenre having highest average rating");
        System.out.println(AvgHighName + " : " + highestAvg);


        // 9. Find all unique directors using HashSet and display their count.
        HashSet<String> uniqueDirectors = new HashSet<>();
        for (Movie mov : movies) {
            uniqueDirectors.add(mov.director);
        }
        
        System.out.println("\nUnique Movie Directors:");
        for (String director : uniqueDirectors) {
            System.out.println("- " + director);
        }
        System.out.println("\nTotal Unique Directors: " + uniqueDirectors.size());


        // 10. Sort movies by rating in descending order and display the top 3 movies.
        movies.sort(new Comparator<Movie>() {
            @Override
            public int compare(Movie m1, Movie m2) {
                return Double.compare(m2.rating, m1.rating);
            }
        });

        System.out.println();
        int count = 0 ;
        for (Movie mov : movies) {
            if (count < 3) {
                System.out.println(mov);
                count++;
            }
        }

        
        // 11. Find the movie with the highest number of votes.
        int highTotalVotes = Integer.MIN_VALUE;
        String movieName = "";
        for (Movie mov : movies) {
            if (mov.totalVotes > highTotalVotes) {
                highTotalVotes = mov.totalVotes;
                movieName = mov.movieName;
            }
        }
        System.out.println("\nMovie with the highest number of votes.");
        System.out.println(movieName + " : " + highTotalVotes);


        // 12. Calculate total votes received by all movies.
        int totalVotesReceived = 0;
        for (Movie mov : movies) {
            totalVotesReceived += mov.totalVotes;
        }
        System.out.println("\nTotal votes received by all movies are : " + totalVotesReceived);


        // 13. Find movies having more than 1,000 votes.
        for (Movie mov : movies) {
            if (mov.totalVotes > 1000) {
                System.out.println(mov);
            }
        }


        // 14. Calculate total votes for each director using a HashMap.
        HashMap<String, Integer> votesDirect = new HashMap<>();
        for (Movie mov : movies) {
            votesDirect.put(
                mov.director, votesDirect.getOrDefault(mov.director, 0) + mov.totalVotes);
        }

        System.out.println();
        for (Map.Entry<String, Integer> entry : votesDirect.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }

        // 15. Find the director whose movies have the highest combined votes.
        int highestVotes = Integer.MIN_VALUE;
        String highestVoteDirector = "";

        for (Map.Entry<String, Integer> entry : votesDirect.entrySet()) {
            if (entry.getValue() > highestVotes) {
                highestVotes = entry.getValue();
                highestVoteDirector = entry.getKey();
            }
        }

        System.out.println("\nDirector Having Highest Combined Votes:");
        System.out.println(highestVoteDirector + " : " + highestVotes);


    }
}
