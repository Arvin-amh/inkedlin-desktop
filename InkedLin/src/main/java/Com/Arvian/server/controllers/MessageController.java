package Com.Arvian.server.controllers;

import Com.Arvian.server.data_access.MessageDAO;
import Com.Arvian.server.models.Message;

import java.sql.SQLException;
import java.util.ArrayList;

public class MessageController {
    private final MessageDAO messageDAO;

    public MessageController() throws SQLException {
        messageDAO = new MessageDAO();
    }

    public void addMessage(String id, String sender, String receiver, String text) throws SQLException {
        messageDAO.saveMessage(new Message(id, sender, receiver, text));
    }

    public String getMessages(String u1, String u2) throws SQLException {
        ArrayList<Message> messages = messageDAO.getMessages(u1, u2);
        if (messages == null) return null;
        return listToJson(messages);
    }

    public void deleteMessage(String id) throws SQLException {
        messageDAO.deleteMessage(id);
    }

    public void deleteAll() throws SQLException {
        messageDAO.deleteAll();
    }

    public String getNotify(String receiver, int cnt) throws SQLException {
        ArrayList<Message> messages = messageDAO.getNotify(receiver);
        if (messages == null) return null;
        cnt = Integer.min(cnt, messages.size());
        return listToJson(new ArrayList<>(messages.subList(messages.size() - cnt, messages.size())));
    }

    private String messageToJson(Message message) {
        return "{"
                + "\"id\":\"" + message.getId() + "\","
                + "\"sender\":\"" + message.getSender() + "\","
                + "\"receiver\":\"" + message.getReceiver() + "\","
                + "\"text\":\"" + message.getText() + "\""
                + "}";
    }

    private <T> String listToJson(ArrayList<T> list) {
        StringBuilder json = new StringBuilder("[");
        for (int i = 0; i < list.size(); i++) {
            T item = list.get(i);
            if (i > 0) json.append(",");
            if (item instanceof Message) {
                json.append(messageToJson((Message) item));
            }
        }
        json.append("]");
        return json.toString();
    }
}
