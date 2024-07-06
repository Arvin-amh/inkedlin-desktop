package Com.Arvian.server.controllers;

import Com.Arvian.server.data_access.FollowDAO;
import Com.Arvian.server.data_access.UserDAO;
import Com.Arvian.server.models.Follow;

import java.sql.SQLException;
import java.util.ArrayList;

public class FollowController {
    private final FollowDAO followDAO;
    private final UserDAO userDAO;

    public FollowController() throws SQLException {
        followDAO = new FollowDAO();
        userDAO = new UserDAO();
    }

    public void createFollowTable() throws SQLException {
        followDAO.createFollowTable();
    }

    public void saveFollow(String follower, String followed) throws SQLException {
        Follow follow = new Follow(follower, followed);
        if (userDAO.getUser(follower) == null || userDAO.getUser(followed) == null) throw new SQLException("User does not exist");
        followDAO.saveFollow(follow);
    }

    public void deleteFollows() throws SQLException {
        followDAO.deleteFollows();
    }

    public void deleteFollow(String follower, String followed) throws SQLException {
        Follow follow = new Follow(follower, followed);
        followDAO.deleteFollow(follow);
    }

    public String getFollows() throws SQLException {
        ArrayList<Follow> follows = followDAO.getFollows();
        if (follows == null) return null;
        return listToJson(follows);
    }

    public String getFollowers(String followedId) throws SQLException {
        ArrayList<Follow> followers = followDAO.getFollowers(followedId);
        if (followers == null) return null;
        return listToJson(followers);
    }

    public String getFollowings(String followerId) throws SQLException {
        ArrayList<Follow> followings = followDAO.getFollowings(followerId);
        if (followings == null) return null;
        return listToJson(followings);
    }

    public boolean checkFollow(String follower, String followed) {
        try {
            Follow follow = new Follow(follower, followed);
            return followDAO.checkFollow(follow);
        } catch (SQLException e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        }
    }

    private String followToJson(Follow follow) {
        return "{"
                + "\"follower\":\"" + follow.getFollower() + "\","
                + "\"followed\":\"" + follow.getFollowed() + "\""
                + "}";
    }

    private <T> String listToJson(ArrayList<T> list) {
        StringBuilder json = new StringBuilder("[");
        for (int i = 0; i < list.size(); i++) {
            T item = list.get(i);
            if (i > 0) json.append(",");
            if (item instanceof Follow) {
                json.append(followToJson((Follow) item));
            }
        }
        json.append("]");
        return json.toString();
    }
}
