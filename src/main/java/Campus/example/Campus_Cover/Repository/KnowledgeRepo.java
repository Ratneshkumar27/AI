


package Campus.example.Campus_Cover.Repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Repository;

import Campus.example.Campus_Cover.Model.Knowledge;
import javax.sql.DataSource;

@Repository
public class KnowledgeRepo {

    private final DataSource dataSource;

    public KnowledgeRepo(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    public Boolean addKnowledge(Knowledge knowledge) {
        String query = "INSERT INTO knowledge(indent, tag, response) VALUES(?,?,?)";

        try (Connection con = dataSource.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setString(1, knowledge.getIndent());
            ps.setString(2, knowledge.getTag());
            ps.setString(3, knowledge.getResponse());

            ps.executeUpdate();
            return true;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public List<Knowledge> getbyindent(String indent) {

        List<Knowledge> knowledgeList = new ArrayList<>();

        String query = "SELECT * FROM knowledge WHERE indent=?";

        try (Connection con = dataSource.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setString(1, indent);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    Knowledge knowledge = new Knowledge();

                    knowledge.setKnowledgeID(rs.getInt("knowledgeID"));
                    knowledge.setIndent(rs.getString("indent"));
                    knowledge.setTag(rs.getString("tag"));
                    knowledge.setResponse(rs.getString("response"));

                    knowledgeList.add(knowledge);
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return knowledgeList;
    }

    public List<Knowledge> getAllKnowledge() {

        List<Knowledge> knowledgeList = new ArrayList<>();

        String query = "SELECT knowledgeID, indent, tag, response FROM knowledge ORDER BY knowledgeID";

        try (Connection con = dataSource.getConnection();
             PreparedStatement ps = con.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Knowledge knowledge = new Knowledge();

                knowledge.setKnowledgeID(rs.getInt("knowledgeID"));
                knowledge.setIndent(rs.getString("indent"));
                knowledge.setTag(rs.getString("tag"));
                knowledge.setResponse(rs.getString("response"));

                knowledgeList.add(knowledge);
            }

        } catch (SQLException e) {
            throw new IllegalStateException("Failed to load knowledge entries", e);
        }

        return knowledgeList;
    }
}
