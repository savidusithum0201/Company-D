import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.UUID; // Universally Unique Identifier

// Generates anonymous sample feedback responses for testing and demos
public class SampleDataGenerator {

    // Stores a single question answer without any student or session-link data
    public record AnswerRecord(String questionId, String value) {}

    // Represents one anonymous submission with date only (no exact timestamp or student ID)
    public record AnonymousFeedbackResponse(
            String responseId,
            String sessionId,
            String moduleCode,
            String semester,
            LocalDate responseDate,
            List<AnswerRecord> answers
    ) {}

    // Choice options matching the SLIIT feedback form fields
    private static final List<String> ATTENDANCE_OPTIONS = List.of("90%", "70-89%", "50-69%", "20-49%", "<20%");
    private static final List<String> EXPECTED_GRADE_OPTIONS = List.of("A", "B", "C", "D", "F");
    private static final List<String> WORKLOAD_OPTIONS = List.of("Too light", "Appropriate", "Too heavy");
    private static final List<String> YES_NO_OPTIONS = List.of("Yes", "No");

    // Sample free-text comments covering positive, constructive, and blank/none replies
    private static final List<String> LECTURER_COMMENTS = List.of(
            "Explanations are clear and connected to practical examples.",
            "Well-structured sessions and helpful responses to questions.",
            "Sometimes the pace picks up on key points, so extra notes help.",
            "Good consultation availability and practical guidance.",
            "No additional comments"
    );

    private static final List<String> MODULE_COMMENTS = List.of(
            "Lab and tutorial tasks reinforce the lecture concepts well.",
            "Good foundational module; AC analysis takes extra practice.",
            "Workload feels reasonable overall for the credit weight.",
            "More hands-on lab practice would make tough topics easier.",
            "No comment"
    );

    // Builds a list of at least 30 anonymous feedback responses using a fixed seed for repeatability
    public List<AnonymousFeedbackResponse> generateResponses(
            int count,
            String sessionId,
            String moduleCode,
            String semester,
            LocalDate responseDate,
            long seed
    ) {
        if (count < 30) {
            throw new IllegalArgumentException("Sample dataset must generate at least 30 responses.");
        }

        Random random = new Random(seed);
        List<AnonymousFeedbackResponse> responses = new ArrayList<>(count);

        for (int i = 0; i < count; i++) {
            List<AnswerRecord> answers = new ArrayList<>();

            // Add background context choices (attendance, expected grade, workload)
            answers.add(new AnswerRecord("CTX_ATTENDANCE", pickWeightedAttendance(random)));
            answers.add(new AnswerRecord("CTX_GRADE", pickWeightedGrade(random)));
            answers.add(new AnswerRecord("CTX_WORKLOAD", pickWeightedWorkload(random)));

            // Add 1-5 rating answers for lecturer items
            for (int q = 1; q <= 8; q++) {
                answers.add(new AnswerRecord("L_A" + q, String.valueOf(pickWeightedRating(random))));
            }

            // Add Yes/No answers for lecturer session planning and delivery items
            answers.add(new AnswerRecord("L_B9_1", pickYesNo(random, 0.90)));
            answers.add(new AnswerRecord("L_B9_2", pickYesNo(random, 0.88)));
            answers.add(new AnswerRecord("L_B10_1", pickYesNo(random, 0.86)));
            answers.add(new AnswerRecord("L_B10_2", pickYesNo(random, 0.20)));
            answers.add(new AnswerRecord("L_B10_3", pickYesNo(random, 0.15)));
            answers.add(new AnswerRecord("L_B10_4", pickYesNo(random, 0.25)));
            answers.add(new AnswerRecord("L_B10_5", pickYesNo(random, 0.22)));

            // Add 1-5 rating answers for module materials, labs/tutorials, and resources
            for (int q = 1; q <= 3; q++) {
                answers.add(new AnswerRecord("M_" + q, String.valueOf(pickWeightedRating(random))));
            }

            // Add sample free-text comments for lecturer and module sections
            answers.add(new AnswerRecord("CMT_LECTURER", LECTURER_COMMENTS.get(i % LECTURER_COMMENTS.size())));
            answers.add(new AnswerRecord("CMT_MODULE", MODULE_COMMENTS.get(i % MODULE_COMMENTS.size())));

            // Shuffle answers so stored order cannot reveal submission patterns
            Collections.shuffle(answers, random);

            // Create response with only anonymous ID, session/module info, and date
            AnonymousFeedbackResponse response = new AnonymousFeedbackResponse(
                    "RESP-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase(),
                    sessionId,
                    moduleCode,
                    semester,
                    responseDate,
                    List.copyOf(answers)
            );
            responses.add(response);
        }

        return responses;
    }

    // Weighted helpers produce realistic distributions rather than uniform random noise
    private int pickWeightedRating(Random random) {
        int roll = random.nextInt(100);
        if (roll < 55) return 1;
        if (roll < 80) return 2;
        if (roll < 92) return 3;
        if (roll < 97) return 4;
        return 5;
    }

    private String pickWeightedAttendance(Random random) {
        int roll = random.nextInt(100);
        if (roll < 65) return ATTENDANCE_OPTIONS.get(0);
        if (roll < 92) return ATTENDANCE_OPTIONS.get(1);
        if (roll < 98) return ATTENDANCE_OPTIONS.get(2);
        if (roll < 99) return ATTENDANCE_OPTIONS.get(3);
        return ATTENDANCE_OPTIONS.get(4);
    }

    private String pickWeightedGrade(Random random) {
        int roll = random.nextInt(100);
        if (roll < 55) return EXPECTED_GRADE_OPTIONS.get(0);
        if (roll < 85) return EXPECTED_GRADE_OPTIONS.get(1);
        if (roll < 96) return EXPECTED_GRADE_OPTIONS.get(2);
        if (roll < 99) return EXPECTED_GRADE_OPTIONS.get(3);
        return EXPECTED_GRADE_OPTIONS.get(4);
    }

    private String pickWeightedWorkload(Random random) {
        int roll = random.nextInt(100);
        if (roll < 8) return WORKLOAD_OPTIONS.get(0);
        if (roll < 78) return WORKLOAD_OPTIONS.get(1);
        return WORKLOAD_OPTIONS.get(2);
    }

    private String pickYesNo(Random random, double yesProbability) {
        return random.nextDouble() < yesProbability ? YES_NO_OPTIONS.get(0) : YES_NO_OPTIONS.get(1);
    }

    // Counts how many times each 1-5 rating appears for a given question
    public Map<String, Integer> summarizeRatingQuestion(List<AnonymousFeedbackResponse> responses, String questionId) {
        Map<String, Integer> counts = new LinkedHashMap<>();
        for (int r = 1; r <= 5; r++) {
            counts.put(String.valueOf(r), 0);
        }
        for (AnonymousFeedbackResponse response : responses) {
            for (AnswerRecord ans : response.answers()) {
                if (ans.questionId().equals(questionId) && counts.containsKey(ans.value())) {
                    counts.put(ans.value(), counts.get(ans.value()) + 1);
                }
            }
        }
        return counts;
    }

    // Runs a quick sample generation and prints summary output for verification
    public static void main(String[] args) {
        SampleDataGenerator generator = new SampleDataGenerator();
        List<AnonymousFeedbackResponse> dataset = generator.generateResponses(
                35,
                "SES-EC1022-2026-S1",
                "EC1022",
                "2026-S1",
                LocalDate.of(2026, 12, 1),
                20261201L
        );

        System.out.println("Generated anonymous responses: " + dataset.size());
        System.out.println("Sample response 1 ID: " + dataset.get(0).responseId()
                + " | Date: " + dataset.get(0).responseDate()
                + " | Answers: " + dataset.get(0).answers().size());
        System.out.println("Rating distribution for L_A1: " + generator.summarizeRatingQuestion(dataset, "L_A1"));
        System.out.println("Rating distribution for M_2:  " + generator.summarizeRatingQuestion(dataset, "M_2"));
    }
}
