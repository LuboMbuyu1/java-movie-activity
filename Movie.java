/**
 * Movie.java
 * A simple app to store and display movie information
 */
public class Movie {
    // Store movie name and rating
    private String movieName;
    private String rating;
    
    // Default constructor - no values set yet
    public Movie() {
        this.movieName = "";
        this.rating = "";
    }
    
    // Constructor with values
    public Movie(String movieName, String rating) {
        this.movieName = movieName;
        this.rating = rating;
    }
    
    // Get movie name
    public String getMovieName() {
        return movieName;
    }
    
    // Set movie name
    public void setMovieName(String movieName) {
        this.movieName = movieName;
    }
    
    // Get movie rating
    public String getRating() {
        return rating;
    }
    
    // Set movie rating
    public void setRating(String rating) {
        this.rating = rating;
    }
    
    // Print movie details
    public void displayMovieInfo() {
        System.out.println("Movie Name: " + movieName);
        System.out.println("Rating: " + rating);
        System.out.println("--------------------------");
    }
    
    // Main method - runs the program
    public static void main(String[] args) {
        // Print header
        System.out.println("=================================");
        System.out.println("   Movies On Us - Movie List     ");
        System.out.println("=================================\n");
        
        // Create first movie using default constructor
        Movie firstMovie = new Movie();
        firstMovie.setMovieName("The Great Adventure");
        firstMovie.setRating("PG-13");
        
        // Create second movie using constructor with values
        Movie secondMovie = new Movie("Mystery Night", "R");
        
        // Create third movie using constructor with values
        Movie thirdMovie = new Movie("Comedy Central", "PG");
        
        // Display movie 1 info
        System.out.println("Movie 1:");
        firstMovie.displayMovieInfo();
        
        // Display movie 2 info
        System.out.println("Movie 2:");
        secondMovie.displayMovieInfo();
        
        // Display movie 3 info
        System.out.println("Movie 3:");
        thirdMovie.displayMovieInfo();
        
        // Show how to use getter methods
        System.out.println("\n=== Using Getter Methods ===");
        System.out.println("Movie 1 Name: " + firstMovie.getMovieName());
        System.out.println("Movie 1 Rating: " + firstMovie.getRating());
    }
}
