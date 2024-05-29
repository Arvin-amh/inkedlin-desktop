package Com.Arvian.Server.models;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Date;

public class Like {
    @JsonProperty("likeId")
    private String id;
    @JsonProperty("userId")
    private String userId;
    @JsonProperty("postId")
    private String postId;
    @JsonProperty("createdAt")
    private Date createdAt;

    public Like(String id, String userId, String postId, Date createdAt) {
        this.id = id;
        this.userId = userId;
        this.postId = postId;
        this.createdAt = createdAt;
    }

    public Like() {

    }

    public String getId() {
        return id;
    }

    public String getUserId() {
        return userId;
    }

    public String getPostId() {
        return postId;
    }

    public Date getCreatedAt() {
        return createdAt;
    }

    @Override
    public String toString() {
        return "Like{" +
                "id='" + id + '\'' +
                ", userId='" + userId + '\'' +
                ", tweetId='" + postId + '\'' +
                ", createdAt=" + createdAt +
                '}';
    }
}
