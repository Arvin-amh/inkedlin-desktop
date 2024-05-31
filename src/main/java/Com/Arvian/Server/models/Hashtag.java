package Com.Arvian.Server.models;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.ArrayList;

public class Hashtag {
    @JsonProperty("HashtagId")
    private String HashtagId;
    @JsonProperty("HashtagPostsId")
    private ArrayList<String> HashtagPostsId;

    public String getHashtagId() {
        return HashtagId;
    }

    public void setHashtagId(String hashtagId) {
        HashtagId = hashtagId;
    }

    public ArrayList<String> getPostsId() {
        return HashtagPostsId;
    }

    public void setHashtagPostsId(ArrayList<String> postsId) {
        HashtagPostsId = postsId;
    }
    public void setHashtagPostsId(String[] postsId) {
        for (String postid : postsId) {
            this.HashtagPostsId.add(postid);
        }
    }
    public void setHashtagPostsId(String postsId) {
        this.HashtagPostsId.add(postsId);
    }
}

