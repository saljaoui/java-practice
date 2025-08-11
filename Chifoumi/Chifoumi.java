public class Chifoumi {
    public static ChifoumiAction getActionBeatenBy(ChifoumiAction chifoumiAction) {
        // your code here
        if (ChifoumiAction.ROCK == chifoumiAction) {
            return ChifoumiAction.SCISSOR;
        } else if (ChifoumiAction.PAPER == chifoumiAction) {
            return ChifoumiAction.ROCK;
        } else {
            return ChifoumiAction.PAPER;
        }
    }
}