
package Campus.example.Campus_Cover.Service;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.regex.Pattern;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import Campus.example.Campus_Cover.Model.Knowledge;
import Campus.example.Campus_Cover.Repository.KnowledgeRepo;

@Service
public class Knowledge_service {
     private static final Pattern NON_ALPHANUMERIC = Pattern.compile("[^\\p{L}\\p{N}]+");
     private static final String NO_MATCH_RESPONSE = "details are not available.";

     @Autowired
     private KnowledgeRepo repo;

     public Boolean addKnowledge(Knowledge knowledge) {
          return repo.addKnowledge(knowledge);
     }

     public List<Knowledge> getbyindent(String indent){
          return repo.getbyindent(indent);
     }

     public String getResponse(String userMessage) {
          String normalizedMessage = normalize(userMessage);
          if (normalizedMessage.isEmpty()) {
               return NO_MATCH_RESPONSE;
          }

          Set<String> messageTokens = new HashSet<>(Arrays.asList(normalizedMessage.split("\\s+")));
          Knowledge bestMatch = null;
          int bestMatchScore = 0;

          for (Knowledge knowledge : repo.getAllKnowledge()) {
               String normalizedTag = normalize(knowledge.getTag());
               if (normalizedTag.isEmpty()) {
                    continue;
               }

               Set<String> tagTokens = new HashSet<>(Arrays.asList(normalizedTag.split("\\s+")));
               if (messageTokens.containsAll(tagTokens) && tagTokens.size() > bestMatchScore) {
                    bestMatch = knowledge;
                    bestMatchScore = tagTokens.size();
               }
          }

          return bestMatch == null ? NO_MATCH_RESPONSE : bestMatch.getResponse();
     }

     private String normalize(String value) {
          if (value == null) {
               return "";
          }
          return NON_ALPHANUMERIC.matcher(value.toLowerCase(Locale.ROOT)).replaceAll(" ").trim();
     }
}
