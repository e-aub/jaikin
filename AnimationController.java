import java.util.Timer;
import java.util.TimerTask;
import java.awt.Frame;

public class AnimationController {
    private PointManager pointManager;
    private Timer timer;
    private int currentStep = 0;
    private final int totalSteps = 7;
    private Frame window;
    private boolean isAnimating;

    public AnimationController(PointManager pointManager) {
        this.pointManager = pointManager;
    }

    public void setWindow(Frame window) {
        this.window = window;
    }

    public boolean isAnimating(){
        return this.isAnimating;
    }

    public void startAnimation() {
        if (timer == null) {
            this.isAnimating = true;
            timer = new Timer();
            this.pointManager.saveOriginalPoints();
            timer.scheduleAtFixedRate(new TimerTask() {
                @Override
                public void run() {
                    if (currentStep < totalSteps) {
                        ChaikinAlgorithm.chaikin(pointManager);
                        currentStep++;
                        if (window != null) {
                            window.repaint();
                        }
                    } else {
                        pointManager.reset();
                        window.repaint();
                        currentStep = 0;
                    }
                }
            }, 0, 1500);
        }
    }

    public void stopAnimation() {
        if (timer != null) {
            this.isAnimating = false;
            timer.cancel();
            timer = null;
            currentStep = 0;
        }
    }
}
