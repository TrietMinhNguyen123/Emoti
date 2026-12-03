package animation;

import Models.Emotion;

public class ExpressionPose {
    private final Emotion emotion;
    private final double left_eyebrow_rotation;
    private final double right_eyebrow_rotation;
    private final double eyebrowOpacity;
    private final double cheekOpacity;
    private final double handOpacity;
    private final double handY;
    private final double marksX;
    private final double marksY;
    private final double scaredMarksOpacity;
    private final double angryMarksOpacity;
    private final double facePosition;
    public ExpressionPose(Emotion emotion, double left_eyebrow_rotation, double right_eyebrow_rotation, double eyebrowOpacity,double cheekOpacity,double handOpacity,double handY,double marksX, double marksY, double y) {
        this.emotion = emotion;
        this.left_eyebrow_rotation = left_eyebrow_rotation;
        this.right_eyebrow_rotation = right_eyebrow_rotation;
        this.eyebrowOpacity = eyebrowOpacity;
        this.cheekOpacity = cheekOpacity;
        this.handOpacity = handOpacity;
        this.handY = handY;
        this.marksX = marksX;
        this.marksY = marksY;
        this.facePosition = y;
        scaredMarksOpacity = (emotion == Emotion.SCARED? 1.0 : 0.0);
        angryMarksOpacity = (emotion == Emotion.ANGRY? 1.0 : 0.0);

    }


    public static ExpressionPose forEmotion(Emotion emotion) {
        switch (emotion) {
            case DEFAULT -> {
                return new ExpressionPose(emotion, 0, 0, 0, 0, 0, 300, 650, 125, 0);
            }
            case HAPPY -> {
                return new ExpressionPose(emotion, 0, 0, 0, 0.45, 0, 300, 650, 125,-50);
            }
            case SAD -> {
                return new ExpressionPose(emotion, 0, 0, 0, 0, 0, 300, 650, 125, 50);
            }
            case ANGRY -> {
                return new ExpressionPose(emotion, 28, -28, 1, 0, 0, 300, 650, 100,-10);
            }
            case SCARED -> {
                return new ExpressionPose(emotion, 0, 0, 0, 0, 1, 250, 675, 150,-50);
            }
            case INDIFFERENT -> {
                return new ExpressionPose(emotion, 0, 0, 1, 0, 0, 300, 650, 125,50);
            }
        }
        return null;
    }


//    Getter Methods
    public Emotion getEmotion(){
        return emotion;
    }

    public double getAngryMarksOpacity() {
        return angryMarksOpacity;
    }

    public double getScaredMarksOpacity() {
        return scaredMarksOpacity;
    }

    public double getCheekOpacity() {
        return cheekOpacity;
    }

    public double getEyebrowOpacity() {
        return eyebrowOpacity;
    }

    public double getHandOpacity() {
        return handOpacity;
    }

    public double getHandY() {
        return handY;
    }

    public double getMarksX() {
        return marksX;
    }

    public double getMarksY() {
        return marksY;
    }

    public double getLeft_eyebrow_rotation() {
        return left_eyebrow_rotation;
    }

    public double getRight_eyebrow_rotation() {
        return right_eyebrow_rotation;
    }

    public double getFacePosition() {
        return facePosition;
    }
}
