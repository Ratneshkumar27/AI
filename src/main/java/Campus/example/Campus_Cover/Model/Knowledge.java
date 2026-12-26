package Campus.example.Campus_Cover.Model;

public class Knowledge {
    private int knowledgeID;
    private String indent;
    private String tag;
    private String response;
    public Knowledge() {
    }

    public Knowledge(int knowledgeID, String indent, String tag, String response) {
        this.knowledgeID = knowledgeID;
        this.indent = indent;
        this.tag = tag;
        this.response = response;
    }

    public int getKnowledgeID() {
        return knowledgeID;
    }
    public  void setKnowledgeID(int knowledgeID){
        this.knowledgeID=knowledgeID;
    }
    public String getIndent() {
        return indent;
    }
    public void setIndent(String indent) {
        this.indent = indent;
    }
    public String getTag() {
        return tag;
    }
    public  void setTag(String tag){
        this.tag=tag;
    }
    public String getResponse() {
        return response;
    }
    public void setResponse(String response) {
        this.response = response;
    }
}