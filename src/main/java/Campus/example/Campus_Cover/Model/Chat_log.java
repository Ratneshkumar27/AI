package Campus.example.Campus_Cover.Model;

import java.security.Timestamp;

public class Chat_log {
    private Integer historyID;
    private Integer userID;
    private Integer groupID;
    private String message;
    private String insert_date;;

       public Chat_log() {
    }
public  Chat_log(Integer historyID,
     Integer userID,
     Integer groupID,
     String Message,
     String insert_date){
           this.historyID=historyID;
           this.userID=userID;
              this.groupID=groupID;
            this.message=Message;
            this.insert_date=insert_date;
    }
  

    public Integer getHistoryID() {
        return historyID;
    }
    public void setHistoryID( Integer historyID) {
        this.historyID = historyID;
    }
    public Integer getUserID() {
        return userID;
}
    public void setUserID(Integer userID) {
        this.userID = userID;
    }
    public Integer  getGroupID() {
        return groupID;
    }
    public void setGroupID(Integer groupID) {
        this.groupID = groupID;
    }
    public String getMessage() {
        return message;
    }
    public void setMessage(String message) {
        this.message = message;
    }
    public String getInsert_date() {
        return insert_date;
    }
    public void setInsert_date( String insert_date) {
        this.insert_date = insert_date;
    }
}

