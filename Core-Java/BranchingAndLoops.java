public class BranchingAndLoops {
    public static void main(String[] args) {
        int[] scores = {82, 59, 94, 0, 76, -1};
        int passed = 0;
        int total = 0;
        int validScores = 0;

        for (int score : scores) {
            if (score < 0 || score > 100) {
                System.out.println("Ignoring invalid score: " + score);
                continue;
            }
            if (score == 0) {
                System.out.println("A zero score was recorded.");
            }

            total += score;
            validScores++;
            if (score >= 60) {
                passed++;
            }
        }

        if (validScores == 0) {
            System.out.println("No valid scores were provided.");
            return;
        }

        int average = total / validScores;
        String result;
        switch (average / 10) {
            case 10:
            case 9:
                result = "Excellent";
                break;
            case 8:
            case 7:
                result = "Good";
                break;
            case 6:
                result = "Pass";
                break;
            default:
                result = "Needs improvement";
        }

        System.out.println("Average score: " + average);
        System.out.println("Students passing: " + passed);
        System.out.println("Class result: " + result);
    }
}
