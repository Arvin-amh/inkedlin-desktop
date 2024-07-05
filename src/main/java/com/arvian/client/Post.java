package com.arvian.client;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Date;

public class Post {
    @JsonProperty("postId")
    private String postId;
    @JsonProperty("postPicLoc")
    private String pospicLoc;

    @JsonProperty("ownerId")
    private String ownerId;

    @JsonProperty("text")
    private String text;

    @JsonProperty("likesCount")
    private int likesCount;

    @JsonProperty("commentsCount")
    private int commentsCount;

    @JsonProperty("sharesCount")
    private int sharesCount;

    @JsonProperty("viewsCount")
    private int viewsCount;

    @JsonProperty("createdAt")
    private Date createdAt;

    public Post(String postId, String ownerId, String text, int likesCount, int commentsCount, int sharesCount, int viewsCount, Date createdAt, String pospicLoc) {
        this.postId = postId;
        this.ownerId = ownerId;
        this.text = text;
        this.likesCount = likesCount;
        this.commentsCount = commentsCount;
        this.sharesCount = sharesCount;
        this.viewsCount = viewsCount;
        this.createdAt = createdAt;
        this.pospicLoc = pospicLoc;
    }
    public Post(String postId, String ownerId, String text, String pospicLoc) {
        this.postId = postId;
        this.ownerId = ownerId;
        this.text = text;
        this.pospicLoc = pospicLoc;
        likesCount = 0;
        commentsCount = 0;
        sharesCount = 0;
        viewsCount = 0;
    }

    public Post() {

    }

    // getters and setters for all fields

    @Override
    public String toString() {
        return "Post{" +
                "postId='" + postId + '\'' +
                ", ownerId='" + ownerId + '\'' +
                ", text='" + text + '\'' +
                ", likesCount=" + likesCount +
                ", commentsCount=" + commentsCount +
                ", sharesCount=" + sharesCount +
                ", viewsCount=" + viewsCount +
                ", createdAt=" + createdAt +
                ", pospicLoc='" + pospicLoc + '\'' +
                '}';
    }

    public String getPostId() {
        return postId;
    }

    public void setPostId(String postId) {
        this.postId = postId;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public void setOwnerId(String ownerId) {
        this.ownerId = ownerId;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    public int getLikesCount() {
        return likesCount;
    }

    public void setLikesCount(int likesCount) {
        this.likesCount = likesCount;
    }

    public int getCommentsCount() {
        return commentsCount;
    }

    public void setCommentsCount(int commentsCount) {
        this.commentsCount = commentsCount;
    }

    public int getSharesCount() {
        return sharesCount;
    }

    public void setSharesCount(int sharesCount) {
        this.sharesCount = sharesCount;
    }

    public int getViewsCount() {
        return viewsCount;
    }

    public void setViewsCount(int viewsCount) {
        this.viewsCount = viewsCount;
    }

    public Date getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Date createdAt) {
        this.createdAt = createdAt;
    }

    public String getPospicLoc() {
        return pospicLoc;
    }

    public void setPospicLoc(String pospicLoc) {
        this.pospicLoc = pospicLoc;
    }
}
