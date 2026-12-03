package animation;

import Models.Emotion;
import graphics.EmotiFace;
import javafx.animation.*;
import javafx.scene.Group;
import javafx.scene.transform.Rotate;
import javafx.util.Duration;
import java.util.concurrent.ThreadLocalRandom;
import javafx.scene.transform.Translate;
import javafx.animation.*;
import javafx.scene.Node;
import javafx.scene.transform.Scale;
import javafx.scene.transform.Translate;
import javafx.scene.transform.Rotate;
import javafx.scene.shape.Line;
import javafx.util.Duration;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

public class IdleAnimator {
    private final EmotiFace face;
    private final AnimationEngine animationEngine;
    private final PauseTransition blinkTimer;
    private final ScaleTransition breathingAnimation;
    private final TranslateTransition floatingAnimation;
    private final PauseTransition tiltTimer;
    private final Timeline tiltAnimation;
    private boolean isRunning;
    private Emotion activeIdleEmotion;
    private Animation activeEmotionAnimation;
    private final PauseTransition emotionActionTimer;
    private final Translate idleOffset;
    private final Rotate idleRotation;
    private final Scale leftEyeIdleScale;
    private final Scale rightEyeIdleScale;
    private final Scale mouthIdleScale;
    private final Scale angryMarksIdleScale;
    private final Translate[] scaredOffsets;
    private final Line[] scaredLines;
    private final double[] scaredLineRestEnds;

    public IdleAnimator(EmotiFace emoti, AnimationEngine engine){
        face = emoti;
        animationEngine = engine;
        blinkTimer = new PauseTransition();
        isRunning = false;
        breathingAnimation = new ScaleTransition(Duration.seconds(2), face.getNode());
        floatingAnimation = new TranslateTransition(Duration.seconds(3), face.getNode());
        tiltAnimation = new Timeline();
        tiltTimer = new PauseTransition();
        emotionActionTimer = new PauseTransition();
        animationEngine.SettledEmotion().addListener(((observable, oldEmotion, newEmotion) -> {
            if(isRunning) {
            updatedEmotionIdle(newEmotion);
            }
        }));
        idleOffset = new Translate(0, 0);
        idleRotation = new Rotate(
                0.0,
                400.0,
                300.0,
                0.0,
                Rotate.X_AXIS
        );
        leftEyeIdleScale = createIdleScale(
                face.getLeft_eye().getNode()
        );

        rightEyeIdleScale = createIdleScale(
                face.getRight_eye().getNode()
        );

        mouthIdleScale = createIdleScale(
                face.getMouth().getNode()
        );

        scaredOffsets = new Translate[] {
                createIdleOffset(face.getLeft_eye().getNode()),
                createIdleOffset(face.getRight_eye().getNode()),
                createIdleOffset(face.getMouth().getNode()),
                createIdleOffset(face.getLeft_hand().getNode()),
                createIdleOffset(face.getRight_hand().getNode()),
                createIdleOffset(face.getEmotion_marks().getNode())
        };
        angryMarksIdleScale = createIdleScale(
                face.getEmotion_marks().getAngryMarks()
        );

        scaredLines = face.getEmotion_marks()
                .getScaredLines();

        scaredLineRestEnds = new double[scaredLines.length];

        for (int i = 0; i < scaredLines.length; i++) {
            scaredLineRestEnds[i] = scaredLines[i].getEndY();
        }

        face.getNode().getTransforms().add(idleRotation);
        face.getNode().getTransforms().add(idleOffset);
    }

    public void start(){
        if(isRunning) return;
        isRunning = true;
        scheduleBlinking();
        configureBreathing();
        configureFloating();
        updatedEmotionIdle(animationEngine.SettledEmotion().get());
    }

    public void stop() {
        isRunning = false;
        blinkTimer.stop();
        breathingAnimation.stop();
        face.getNode().setScaleY(1);
        face.getNode().setScaleX(1);
        floatingAnimation.stop();
        StopCurrentEmotionIdle();
        resetEmotionIdleState();;
    }

    private void updatedEmotionIdle(Emotion emotion){
        StopCurrentEmotionIdle();
        resetEmotionIdleState();
        activeIdleEmotion = emotion;

        if(emotion == null)return;

        switch (emotion){
            case DEFAULT -> startDefaultIdle();
            case SAD -> startSadIdle();
            case ANGRY -> startAngryIdle();
            case HAPPY -> startHappyIdle();
            case SCARED -> startScaredIdle();
            case INDIFFERENT -> startIndifferentIdle();
        }

    }

    private void playHappyNod() {
        activeEmotionAnimation = new Timeline(

                new KeyFrame(
                        Duration.ZERO,
                        new KeyValue(idleOffset.yProperty(), 0.0),
                        new KeyValue(idleRotation.angleProperty(), 0.0)
                ),

                new KeyFrame(
                        Duration.millis(250),

                        new KeyValue(
                                idleOffset.yProperty(),
                                8.0,
                                Interpolator.EASE_BOTH
                        ),

                        new KeyValue(
                                idleRotation.angleProperty(),
                                20.0,
                                Interpolator.EASE_BOTH
                        )
                ),

                new KeyFrame(
                        Duration.millis(500),

                        new KeyValue(
                                idleOffset.yProperty(),
                                0.0,
                                Interpolator.EASE_BOTH
                        ),

                        new KeyValue(
                                idleRotation.angleProperty(),
                                0.0,
                                Interpolator.EASE_BOTH
                        )
                )
        );

        activeEmotionAnimation.setCycleCount(2);
        activeEmotionAnimation.playFromStart();
    }
    private void ScheduleHappyNod(){
        if(!isRunning && !(activeIdleEmotion == Emotion.HAPPY))return;

        double delay = random(3,6);

        emotionActionTimer.setDuration(Duration.seconds(delay));

        emotionActionTimer.setOnFinished(event -> {
                if(!canPerformIdle(Emotion.HAPPY))return;

                playHappyNod();
                ScheduleHappyNod();
                }
        );

        emotionActionTimer.playFromStart();
    }

    private void playSadIdle() {

        idleRotation.setAxis(Rotate.X_AXIS);

        activeEmotionAnimation = new Timeline(

                new KeyFrame(
                        Duration.ZERO,

                        ease(idleOffset.yProperty(), 0),
                        ease(idleRotation.angleProperty(), 0),

                        ease(leftEyeIdleScale.xProperty(), 1),
                        ease(leftEyeIdleScale.yProperty(), 1),

                        ease(rightEyeIdleScale.xProperty(), 1),
                        ease(rightEyeIdleScale.yProperty(), 1)
                ),

                new KeyFrame(
                        Duration.millis(900),

                        ease(idleOffset.yProperty(), 10),
                        ease(idleRotation.angleProperty(), 12),

                        ease(leftEyeIdleScale.xProperty(), 1.06),
                        ease(leftEyeIdleScale.yProperty(), 1.06),

                        ease(rightEyeIdleScale.xProperty(), 1.06),
                        ease(rightEyeIdleScale.yProperty(), 1.06)
                ),

                new KeyFrame(
                        Duration.millis(1800),

                        ease(idleOffset.yProperty(), 8),
                        ease(idleRotation.angleProperty(), 10),

                        ease(leftEyeIdleScale.xProperty(), 1.10),
                        ease(leftEyeIdleScale.yProperty(), 1.10),

                        ease(rightEyeIdleScale.xProperty(), 1.10),
                        ease(rightEyeIdleScale.yProperty(), 1.10)
                )
        );

        activeEmotionAnimation.playFromStart();
    }



    private boolean canPerformIdle(Emotion emotion) {
        return isRunning
                && activeIdleEmotion == emotion
                && !animationEngine.isAnimating();
    }
    private void startDefaultIdle() {
        System.out.println("DEFAULT idle started");
            scheduleTilting();
        }

    private void startSadIdle() {
        System.out.println("SAD idle started");
        playSadIdle();
    }

    private KeyFrame angryFrame(double time, double offsetX, double angle, double markScale) {
        return new KeyFrame(
                Duration.millis(time),

                ease(idleOffset.xProperty(), offsetX),

                ease(idleRotation.angleProperty(), angle),

                ease(angryMarksIdleScale.xProperty(), markScale),

                ease(angryMarksIdleScale.yProperty(), markScale)
        );
    }

    private void playAngryShake() {

        idleRotation.setAxis(Rotate.Y_AXIS);

        double s1 = random(1.05, 1.30);
        double s2 = random(0.85, 1.00);
        double s3 = random(1.10, 1.35);
        double s4 = random(0.90, 1.10);
        double s5 = random(1.05, 1.25);

        activeEmotionAnimation = new Timeline(

                angryFrame(0, 0, 0, 1),

                angryFrame(150, -6, -22, s1),

                angryFrame(300, 6, 22, s2),

                angryFrame(450, -5, -18, s3),

                angryFrame(600, 5, 18, s4),

                angryFrame(750, -3, -10, s5),

                angryFrame(900, 0, 0, 1)
        );

        activeEmotionAnimation.playFromStart();
    }


    private void playScaredFrames(List<KeyFrame> frames, Translate offset, double amplitude, int interval, int duration) {
        frames.add(
                new KeyFrame(
                        Duration.ZERO,
                        ease(offset.xProperty(), 0),
                        ease(offset.yProperty(), 0)
                )
        );

        for (int time = interval;
             time < duration;
             time += interval) {

            double x = random(-amplitude, amplitude);
            double y = random(-amplitude, amplitude);

            frames.add(
                    new KeyFrame(
                            Duration.millis(time),
                            ease(offset.xProperty(), x),
                            ease(offset.yProperty(), y)
                    )
            );
        }

        frames.add(
                new KeyFrame(
                        Duration.millis(duration),
                        ease(offset.xProperty(), 0),
                        ease(offset.yProperty(), 0)
                )
        );
    }

    private void addScaredMarkFrames(List<KeyFrame> frames, int duration) {

        for (int i = 0; i < scaredLines.length; i++) {

            Line line = scaredLines[i];

            double baseY = scaredLineRestEnds[i];

            int interval = 100 + i * 35;

            frames.add(
                    new KeyFrame(
                            Duration.ZERO,
                            ease(line.endYProperty(), baseY)
                    )
            );

            for (int time = interval;
                 time < duration;
                 time += interval) {

                double endY = baseY + random(-15, 15);

                frames.add(
                        new KeyFrame(
                                Duration.millis(time),
                                ease(line.endYProperty(), endY)
                        )
                );
            }

            frames.add(
                    new KeyFrame(
                            Duration.millis(duration),
                            ease(line.endYProperty(), baseY)
                    )
            );
        }
    }

    private void playScaredTremble() {

        int duration = 1200;

        List<KeyFrame> frames = new ArrayList<>();

        // Left eye
        playScaredFrames(frames, scaredOffsets[0], 4, 45, duration);

        // Right eye
        playScaredFrames(frames, scaredOffsets[1], 4, 60, duration);

        // Mouth
        playScaredFrames(frames, scaredOffsets[2], 5, 55, duration);

        // Left hand
        playScaredFrames(frames, scaredOffsets[3], 7, 40, duration);

        // Right hand
        playScaredFrames(frames, scaredOffsets[4], 7, 65, duration);

        // Emotion marks position
        playScaredFrames(frames, scaredOffsets[5], 2, 100, duration);

        // Emotion marks length
        addScaredMarkFrames(frames, duration);

        Timeline trembling = new Timeline(frames.toArray(new KeyFrame[0]));

        activeEmotionAnimation = trembling;

        trembling.setOnFinished(event -> {

            if (activeEmotionAnimation == trembling && canPerformIdle(Emotion.SCARED)) {
                playScaredTremble();
            }
        });

        trembling.playFromStart();
    }

    private void playIndifferentHuh() {

        double opening = random(120, 240);

        double holding = random(150, 650);

        double closing = random(180, 320);

        activeEmotionAnimation = new Timeline(

                new KeyFrame(
                        Duration.ZERO,

                        ease(mouthIdleScale.yProperty(), 0.18)
                ),

                new KeyFrame(
                        Duration.millis(opening),

                        ease(mouthIdleScale.yProperty(), 1.0)
                ),

                new KeyFrame(
                        Duration.millis(opening + holding),

                        ease(mouthIdleScale.yProperty(), 1.0)
                ),

                new KeyFrame(
                        Duration.millis(
                                opening + holding + closing
                        ),

                        ease(mouthIdleScale.yProperty(), 0.18)
                )
        );

        activeEmotionAnimation.playFromStart();
    }

    private void startAngryIdle() {
        System.out.println("ANGRY idle started");
        playAngryShake();
    }

    private void startScaredIdle() {
        System.out.println("SCARED idle started");
        playScaredTremble();
    }

    private void startHappyIdle() {
        System.out.println("HAPPY idle started");
        ScheduleHappyNod();
    }

    private void startIndifferentIdle() {
        System.out.println("INDIFFERENT idle started");
        playIndifferentHuh();
    }


    private void resetEmotionIdleState() {

        // DEFAULT
        face.getNode().setRotate(0.0);

        face.getLeft_eye().stopBlink();
        face.getRight_eye().stopBlink();

        // General emotional transformations
        idleOffset.setX(0.0);
        idleOffset.setY(0.0);

        idleRotation.setAngle(0.0);

        // SAD
        leftEyeIdleScale.setX(1.0);
        leftEyeIdleScale.setY(1.0);

        rightEyeIdleScale.setX(1.0);
        rightEyeIdleScale.setY(1.0);

        // ANGRY
        angryMarksIdleScale.setX(1.0);
        angryMarksIdleScale.setY(1.0);

        // INDIFFERENT
        mouthIdleScale.setX(1.0);
        mouthIdleScale.setY(1.0);

        // SCARED
        for (Translate offset : scaredOffsets) {
            offset.setX(0.0);
            offset.setY(0.0);
        }

        for (int i = 0; i < scaredLines.length; i++) {
            scaredLines[i].setEndY(
                    scaredLineRestEnds[i]
            );
        }
    }

    private void StopCurrentEmotionIdle() {
        emotionActionTimer.stop();

        tiltAnimation.stop();
        tiltTimer.stop();

        if (activeEmotionAnimation != null) {
            activeEmotionAnimation.stop();
            activeEmotionAnimation = null;
        }

        activeIdleEmotion = null;
    }

    private boolean canBlink(){
        return !animationEngine.isAnimating();
    }
    private void scheduleBlinking(){
        if(!isRunning) return;

        double delay = ThreadLocalRandom.current().nextDouble(2.5, 5.5);

        blinkTimer.setDuration(Duration.seconds(delay));

        blinkTimer.setOnFinished(event ->
        {
            if(canBlink()) face.eyes_blink();

            scheduleBlinking();
        });
        blinkTimer.playFromStart();
    }
    private void configureBreathing(){
        breathingAnimation.setFromX(1);
        breathingAnimation.setFromY(1);

        breathingAnimation.setToX(1.035);
        breathingAnimation.setToY(1.035);

        breathingAnimation.setInterpolator(Interpolator.EASE_BOTH);

        breathingAnimation.setAutoReverse(true);
        breathingAnimation.setCycleCount(Animation.INDEFINITE);

        breathingAnimation.playFromStart();
    }
    private void configureFloating(){
        floatingAnimation.setFromY(-0.6);
        floatingAnimation.setToY((0.6));

        floatingAnimation.setInterpolator(Interpolator.EASE_BOTH);
        floatingAnimation.setAutoReverse(true);
        floatingAnimation.setCycleCount(Animation.INDEFINITE);

        floatingAnimation.playFromStart();
    };
    private void playTilt(double angle){
        tiltAnimation.stop();

        tiltAnimation.getKeyFrames().setAll(
                new KeyFrame(
                        Duration.ZERO,
                        new KeyValue(
                                face.getNode().rotateProperty(), 0.0
                        )
                ),

                new KeyFrame(
                        Duration.millis(450),
                        new KeyValue(
                                face.getNode().rotateProperty(),
                                angle,
                                Interpolator.EASE_BOTH
                        )
                ),

                new KeyFrame(
                        Duration.millis(1250),
                        new KeyValue(
                                face.getNode().rotateProperty(), angle
                        )
                ),

                new KeyFrame(
                        Duration.millis(1800),
                        new KeyValue(
                                face.getNode().rotateProperty(),
                                0.0,
                                Interpolator.EASE_BOTH
                        )
                )
        );


        tiltAnimation.playFromStart();
    }
    private boolean canTilt(){
        return (!animationEngine.isAnimating() && animationEngine.getCurrent_emotion() == Emotion.DEFAULT) && !(tiltAnimation.getStatus() == Animation.Status.RUNNING);
    }
    private void scheduleTilting(){
        if(!isRunning) return;

        double delay = random(8,15);

        tiltTimer.setDuration(Duration.seconds(delay));

        tiltTimer.setOnFinished(event -> {

           if(canTilt()) {
               double angle = ThreadLocalRandom.current().nextBoolean() ? 8.0 : -8.0;
               playTilt(angle);
           }
           scheduleTilting();
        });
        tiltTimer.playFromStart();
    }

    private Scale createIdleScale(Node node) {
        Scale scale = new Scale(1.0, 1.0, 0.0, 0.0);
        node.getTransforms().add(scale);
        return scale;
    }
    private Translate createIdleOffset(Node node) {
        Translate offset = new Translate(0.0, 0.0);
        node.getTransforms().add(offset);
        return offset;
    }
    private KeyValue ease(javafx.beans.property.DoubleProperty property, double value) {
        return new KeyValue(property, value, Interpolator.EASE_BOTH);
    }

    private double random(double min, double max ){
        return ThreadLocalRandom.current().nextDouble(min,max);
    }
}
