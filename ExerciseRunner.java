public class ExerciseRunner {

    public static void main(String[] args) {
        Planet planet = new Planet();
        Star expectedStar = new Star();
        Star actualStar = planet.getCenterStar();
        
        System.out.println("Expected Star: " + expectedStar);
        System.out.println("Actual Star: " + actualStar);
        System.out.println("Are they equal? " + actualStar.equals(expectedStar));
        System.out.println("Expected hashCode: " + expectedStar.hashCode());
        System.out.println("Actual hashCode: " + actualStar.hashCode());
        
        // Simple check without AssertJ
        if (!actualStar.equals(expectedStar)) {
            throw new AssertionError("❌ centerStar is not correct");
        }
        System.out.println("✅ Test PASSED!");
    }
}
