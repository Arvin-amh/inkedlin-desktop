package Com.Arvian.Server.models;

import com.fasterxml.jackson.annotation.JsonProperty;

public class Comment {
    @JsonProperty("commentId")
    private String commentId;

    @JsonProperty("commentUserId")
    private String commentUserId;

    @JsonProperty("commentPostId")
    private String commentPostId;

    @JsonProperty("commentContent")
    private String commentContent;

    public Comment() {
    }

    public Comment(String commentId, String commentUserId, String commentTweetId, String commentContent) {
        this.commentId = commentId;
        this.commentUserId = commentUserId;
        this.commentPostId = commentPostId;
        this.commentContent = commentContent;
    }

    public String getCommentId() {
        return commentId;
    }

    public void setCommentId(String commentId) {
        this.commentId = commentId;
    }

    public String getCommentUserId() {
        return commentUserId;
    }

    public void setCommentUserId(String commentUserId) {
        this.commentUserId = commentUserId;
    }

    public String getCommentTweetId() {
        return commentPostId;
    }

    public void setCommentTweetId(String commentTweetId) {
        this.commentPostId = commentTweetId;
    }

    public String getCommentContent() {
        return commentContent;
    }

    public void setCommentContent(String commentContent) {
        this.commentContent = commentContent;
    }
}
