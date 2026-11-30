import java.util.Random;
import java.util.List;
import java.util.Arrays;

public class CharacterAnimationController {

    public enum AnimationState {
        BREATHING,
        RANDOM_ACTION,
        IDLE
    }

    private AnimationState currentState;
    private String currentAnimationFile;
    private final List<String> randomActions;
    private final Random random;
    
    private boolean animationFinished;

    public CharacterAnimationController() {
        this.randomActions = Arrays.asList(
            "Waving.fbx", 
            "Looking.fbx", 
            "Shaking Hands 2.fbx",
            "Talking.fbx"
        );
        this.random = new Random();
        this.currentState = AnimationState.BREATHING;
        this.currentAnimationFile = "Breathing Idle.fbx";
        this.animationFinished = false;
    }

    public void update() {
        if (!animationFinished) {
            return;
        }

        animationFinished = false;

        switch (currentState) {
            case BREATHING:
                currentAnimationFile = getRandomAction();
                currentState = AnimationState.RANDOM_ACTION;
                playAnimation(currentAnimationFile);
                break;

            case RANDOM_ACTION:
                currentAnimationFile = "Breathing Idle.fbx";
                currentState = AnimationState.BREATHING;
                playAnimation(currentAnimationFile);
                break;
                
            default:
                break;
        }
    }

    private String getRandomAction() {
        int index = random.nextInt(randomActions.size());
        return randomActions.get(index);
    }

    private void playAnimation(String fbxFilename) {
        System.out.println("[Animation Engine] Playing: " + fbxFilename);
    }

    public void onAnimationComplete() {
        this.animationFinished = true;
    }

    public String getCurrentAnimationFile() {
        return currentAnimationFile;
    }

    public AnimationState getCurrentState() {
        return currentState;
    }// --- SIMULATION TEST RUNNER ---
    public static void main(String[] args) {
        CharacterAnimationController controller = new CharacterAnimationController();
        System.out.println("--- Starting Animation Simulation ---");

        // Simulate 6 animation cycles
        for (int i = 1; i <= 6; i++) {
            System.out.println("\n[Tick " + i + "] Current State: " + controller.getCurrentState() 
                + " | File: " + controller.getCurrentAnimationFile());
            
            // 1. Simulate the engine updating the frame loop
            controller.update();

            // 2. Simulate the animation playing for a few seconds and finishing
            System.out.println("-> Animation playing...");
            controller.onAnimationComplete(); // Trigger completion flag
            
            // 3. Update again to process the state transition
            controller.update();
        }
    }
}