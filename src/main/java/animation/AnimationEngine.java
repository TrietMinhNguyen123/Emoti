package animation;

import Models.Emotion;
import graphics.EmotiFace;
import graphics.EyePath;
import graphics.MouthPath;
import javafx.animation.*;
import javafx.beans.property.DoubleProperty;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.util.Duration;

import javafx.beans.property.ReadOnlyObjectProperty;
import javafx.beans.property.ReadOnlyObjectWrapper;

public class AnimationEngine {
    private final EmotiFace face;
    private  Timeline timeline;
    private Emotion current_emotion;
    private Emotion target_emotion;
    private final double duration = 375;

    private double[] currentEyePath;
    private double[] currentMouthPath;
    private long transitionId = 0;
    private final ReadOnlyObjectWrapper<Emotion> settledEmotion;


    public AnimationEngine(EmotiFace emotiFace){
        face = emotiFace;
        timeline = null;
        current_emotion = Emotion.DEFAULT;
        target_emotion = Emotion.DEFAULT;
        currentEyePath = EyePath.getPath(Emotion.DEFAULT);
        currentMouthPath = MouthPath.getPath(Emotion.DEFAULT);
        settledEmotion = new ReadOnlyObjectWrapper<>(Emotion.DEFAULT);
    }

    public boolean isAnimating(){
        return timeline != null && timeline.getStatus() == Animation.Status.RUNNING;
    }
    public void stop(){
        transitionId++;
        settledEmotion.set(null);
        if(timeline != null){
            timeline.stop();
        }
    }

    public void transitionTo(Emotion emotion){
        if(emotion == null){throw new RuntimeException("Cannot dont have a emotion");}
        if(isAnimating() && emotion == target_emotion) return;
        target_emotion = emotion;
        double[] startEye = currentEyePath.clone();

        double[] targetEye =
                EyePath.getPath(target_emotion);

        double[] startMouth = currentMouthPath.clone();
        double[] targetMouth =
                MouthPath.getPath(target_emotion);

        ExpressionPose startPose =
                ExpressionPose.forEmotion(current_emotion);

        ExpressionPose targetPose =
                ExpressionPose.forEmotion(target_emotion);


        face.getLeft_eyebrow().setVisible(true);
        face.getRight_eyebrow().setVisible(true);
        face.getRight_hand().setVisible(true);
        face.getLeft_hand().setVisible(true);
        face.getLeft_chee().setVisible(true);
        face.getRight_cheek().setVisible(true);


        double start_left_rotation = face.getLeft_eyebrow().getRotation();
        double start_right_rotation = face.getRight_eyebrow().getRotation();
        double eyebrow_opacity = face.getLeft_eyebrow().getOpacity();
        double cheek_opacity = face.getRight_cheek().getOpacity();
        double hand_opacity = face.getLeft_hand().getOpacity();
        double hand_position = startPose.getHandY();
        double angryMarks_opacity = face.getEmotion_marks().getAngryMarksOpacity();
        double scaredMarks_opacity = face.getEmotion_marks().getSCaredMarksOpacity();
        double startMarksX = startPose.getMarksX();
        double startMarksY = startPose.getMarksY();
        double startFacePosition = face.getNode().getTranslateY();
        stop();
        final long id = transitionId;
        DoubleProperty progress = new SimpleDoubleProperty(0.0);
        progress.addListener((observable, oldValue, newValue) -> {
                    if(id != transitionId) return;
                    double[] eyeCoordinates = ShapeMorpher.interpolate(startEye, targetEye, newValue.doubleValue());



                    double[] mouthCoordinates = ShapeMorpher.interpolate(startMouth, targetMouth, newValue.doubleValue());

                    currentMouthPath = mouthCoordinates;
                    currentEyePath = eyeCoordinates;


                    face.getLeft_eye().setMorpherPath(eyeCoordinates);
                    face.getRight_eye().setMorpherPath(eyeCoordinates);
                    face.getMouth().setMorpherPath(mouthCoordinates);

                    double t = newValue.doubleValue();

                    double leftRotation = ShapeMorpher.lerp(start_left_rotation,targetPose.getLeft_eyebrow_rotation(),t);
                    face.getLeft_eyebrow().setRotation(leftRotation);

                    double rightRotation = ShapeMorpher.lerp(start_right_rotation,targetPose.getRight_eyebrow_rotation(),t);
                    face.getRight_eyebrow().setRotation(rightRotation);

                    double eyeBrownOpacity = ShapeMorpher.lerp(eyebrow_opacity,targetPose.getEyebrowOpacity(),t);
                    face.getRight_eyebrow().setOpacity(eyeBrownOpacity);
                    face.getLeft_eyebrow().setOpacity(eyeBrownOpacity);

                    double cheekOpacity = ShapeMorpher.lerp(cheek_opacity,targetPose.getCheekOpacity(),t);
                    face.getLeft_chee().setOpacity(cheekOpacity);
                    face.getRight_cheek().setOpacity(cheekOpacity);

                    double handPosition = ShapeMorpher.lerp(hand_position,targetPose.getHandY(),t);
                    double handOpacity = ShapeMorpher.lerp(hand_opacity,targetPose.getHandOpacity(),t);
                    face.getLeft_hand().setPosition(90,handPosition);
                    face.getRight_hand().setPosition(710,handPosition);
                    face.getLeft_hand().setOpacity(handOpacity);
                    face.getRight_hand().setOpacity(handOpacity);

                    double MarksOpacity_angry = ShapeMorpher.lerp(angryMarks_opacity, targetPose.getAngryMarksOpacity(),t);
                    double MarksOpacity_scared = ShapeMorpher.lerp(scaredMarks_opacity, targetPose.getScaredMarksOpacity(),1);
                    face.getEmotion_marks().setAngryMarksOpacity(MarksOpacity_angry);
                    face.getEmotion_marks().setScaredMarksOpacity(MarksOpacity_scared);

                    double marksX = ShapeMorpher.lerp(startMarksX, targetPose.getMarksX(),t);
                    double marksY = ShapeMorpher.lerp(startMarksY, targetPose.getMarksY(), t);
                    face.getEmotion_marks().setPosition(marksX,marksY);

                    double facePosition = ShapeMorpher.lerp(startFacePosition, targetPose.getFacePosition(),t);
                    face.getNode().setLayoutY(facePosition);


        });
            timeline = new Timeline(

                    new KeyFrame(
                            Duration.ZERO,
                            new KeyValue(progress, 0.0)
                    ),

                    new KeyFrame(
                            Duration.millis(duration),
                            new KeyValue(
                                    progress,
                                    1.0,
                                    Interpolator.EASE_BOTH
                            )
                    )
            );

            timeline.setOnFinished(event -> {
                if(id != transitionId) return;
                current_emotion = target_emotion;
                face.getLeft_eye().setStyle(current_emotion,false);
                face.getRight_eye().setStyle(current_emotion, true);
                face.getMouth().setStyle(current_emotion);

                assert targetPose != null;
                face.getLeft_eyebrow().setVisible(
                        targetPose.getEyebrowOpacity() > 0
                );
                face.getRight_eyebrow().setVisible(
                        targetPose.getEyebrowOpacity() > 0
                );
                face.getLeft_chee().setVisible(
                        targetPose.getCheekOpacity() > 0
                );
                face.getRight_cheek().setVisible(
                        targetPose.getCheekOpacity() > 0
                );
                face.getRight_hand().setVisible(
                        targetPose.getHandOpacity() > 0
                );
                face.getLeft_hand().setVisible(
                        targetPose.getHandOpacity() > 0
                );

                face.getEmotion_marks().setPosition(
                        targetPose.getMarksX(),
                        targetPose.getMarksY()
                );
                face.getNode().setLayoutY(targetPose.getFacePosition());
                settledEmotion.set(current_emotion);
            } );
        timeline.play();
    }

    public ReadOnlyObjectProperty<Emotion> SettledEmotion(){
        return settledEmotion.getReadOnlyProperty();
    }

    public double getDuration() {
        return duration;
    }

    public EmotiFace getFace() {
        return face;
    }

    public Emotion getCurrent_emotion() {
        return current_emotion;
    }

    public Emotion getTarget_emotion() {
        return target_emotion;
    }

    public Timeline getTimeline() {
        return timeline;
    }
}

