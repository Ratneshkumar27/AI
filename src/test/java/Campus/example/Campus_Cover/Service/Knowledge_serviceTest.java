package Campus.example.Campus_Cover.Service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import Campus.example.Campus_Cover.Model.Knowledge;
import Campus.example.Campus_Cover.Repository.KnowledgeRepo;

@ExtendWith(MockitoExtension.class)
class Knowledge_serviceTest {
    @Mock
    private KnowledgeRepo repo;

    @InjectMocks
    private Knowledge_service service;

    @Test
    void answersUsingTheBestMatchingTagAcrossKnowledgeEntries() {
        Knowledge broadMatch = new Knowledge(1, "exam", "exam", "General exam info");
        Knowledge specificMatch = new Knowledge(2, "exam", "exam schedule", "Schedule response");
        when(repo.getAllKnowledge()).thenReturn(List.of(broadMatch, specificMatch));

        assertEquals("Schedule response", service.getResponse("When is the exam schedule?"));
        verify(repo).getAllKnowledge();
    }

    @Test
    void normalizesPunctuationAndCaseWhenMatchingTags() {
        Knowledge knowledge = new Knowledge(1, "fees", "tuition fee", "Fee response");
        when(repo.getAllKnowledge()).thenReturn(List.of(knowledge));

        assertEquals("Fee response", service.getResponse("TUITION-FEE?"));
    }
}
