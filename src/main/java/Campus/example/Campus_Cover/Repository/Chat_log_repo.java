package Campus.example.Campus_Cover.Repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Repository;

import Campus.example.Campus_Cover.Model.Chat_log;
import javax.sql.DataSource;

@Repository
public class Chat_log_repo {
    private final DataSource dataSource;

    public Chat_log_repo(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    public List<Chat_log> getChatLogs() {
        List<Chat_log> chatLogs = new ArrayList<>();
        String sql = "SELECT historyID, userID, groupID, Message, insert_date FROM chat_log ORDER BY historyID";

        try (Connection con = dataSource.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Chat_log chat = new Chat_log(
                        rs.getInt("historyID"),
                        rs.getInt("userID"),
                        rs.getInt("groupID"),
                        rs.getString("Message"),
                        rs.getString("insert_date"));

                chatLogs.add(chat);
            }
        } catch (SQLException e) {
            throw new IllegalStateException("Failed to load chat history", e);
        }
        return chatLogs;
    }

    public void addChat(Chat_log chat) {
        String sql = "INSERT INTO chat_log(userID, groupID, Message) VALUES(?,?,?)";

        try (Connection con = dataSource.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, chat.getUserID());
            ps.setInt(2, chat.getGroupID());
            ps.setString(3, chat.getMessage());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new IllegalStateException("Failed to save chat message", e);
        }
    }

    public void addExchange(Chat_log userMessage, String assistantMessage) {
        String sql = "INSERT INTO chat_log(userID, groupID, Message) VALUES(?,?,?)";

        try (Connection con = dataSource.getConnection()) {
            con.setAutoCommit(false);
            try (PreparedStatement ps = con.prepareStatement(sql)) {
                insertMessage(ps, userMessage.getUserID(), userMessage.getGroupID(), userMessage.getMessage());
                ps.executeUpdate();
                insertMessage(ps, userMessage.getUserID(), userMessage.getGroupID(), "Assistant: " + assistantMessage);
                ps.executeUpdate();
                con.commit();
            } catch (SQLException e) {
                try {
                    con.rollback();
                } catch (SQLException rollbackError) {
                    e.addSuppressed(rollbackError);
                }
                throw e;
            }
        } catch (SQLException e) {
            throw new IllegalStateException("Failed to save chat exchange", e);
        }
    }

    private void insertMessage(PreparedStatement ps, Integer userID, Integer groupID, String message)
            throws SQLException {
        ps.setInt(1, userID);
        ps.setInt(2, groupID);
        ps.setString(3, message);
    }
}
