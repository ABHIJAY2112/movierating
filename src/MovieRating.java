public class MovieRating {
    private String movieName;
    private double rating;
    private int totalReviews;

    public MovieRating(String movieName, double rating, int totalReviews) {
        this.movieName = movieName;
        this.rating = rating;
        this.totalReviews = totalReviews;
    }

    public void displayRating() {
        System.out.println("=====================================");
        System.out.println("Movie: " + movieName);
        System.out.println("Rating: " + rating + "/10");
        System.out.println("Total Reviews: " + totalReviews);
        System.out.println("=====================================");
    }

    public static void main(String[] args) {
        // Create movie objects with ratings
        MovieRating movie1 = new MovieRating("The Shawshank Redemption", 9.3, 2500000);
        MovieRating movie2 = new MovieRating("The Dark Knight", 9.0, 2800000);
        MovieRating movie3 = new MovieRating("Inception", 8.8, 2400000);
        MovieRating movie4 = new MovieRating("Pulp Fiction", 8.9, 1900000);

        // Display ratings
        System.out.println("\n");
        System.out.println("========== MOVIE RATING SYSTEM ==========");
        System.out.println("\n");
        movie1.displayRating();
        movie2.displayRating();
        movie3.displayRating();
        movie4.displayRating();
    }
}
