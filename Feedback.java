
public class Feedback {

	private int userID;      // 투숙객 ID
    private String comment;   // 후기 내용
    private int rating;       // 평점

    public Feedback(int userID, String comment, int rating) 
    {
        this.userID = userID;
        setComment(comment);
        this.rating = rating;
    }
    
    public int getGuestID() {
        return userID;
    }

    public String getComment() {
        return comment;
    }

    public void setComment(String comment) {
        this.comment = comment;
    }

    public int getRating() {
        return rating;
    }
    
    public String toString() {
        return "투숙객 ID: " + userID + ", 평점: " + rating + ", 후기: " + comment;
    }


}
