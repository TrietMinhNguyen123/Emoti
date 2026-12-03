package graphics;
import Models.Emotion;
import javafx.animation.Animation;
import javafx.animation.Interpolator;
import javafx.animation.KeyFrame;
import javafx.animation.KeyValue;
import javafx.animation.Timeline;
import javafx.scene.effect.DropShadow;
import javafx.scene.shape.SVGPath;
import javafx.util.Duration;
import graphics.EyePath;
import animation.ShapeMorpher;

import static Models.Emotion.DEFAULT;

public class Eye extends FaceComponent {
    private static final double WIDTH = 38;
    private static final double HEIGHT = 88;

    private final SVGPath eyeShape;
    private final Timeline blink;
    private Emotion currentStyle = DEFAULT;

    public Eye() {
        super();
        eyeShape = new SVGPath();
        eyeShape.setFill(getColor());

        DropShadow glow = new DropShadow(12, getColor().deriveColor(0, 1, 1, 0.65));

        eyeShape.setEffect(glow);

        getNode().getChildren().add(eyeShape);

        blink = new Timeline( new KeyFrame(Duration.millis(75),new KeyValue(eyeShape.scaleYProperty(),0.06,Interpolator.EASE_BOTH)), new KeyFrame(
                Duration.millis(170), new KeyValue(eyeShape.scaleYProperty(), 1.0, Interpolator.EASE_BOTH)
        ));

        reset();

    }
    public void setOpeness(double value){
        double openess = Math.clamp(value, 0.06, 1.0);
        eyeShape.setScaleY(openess);
    }

    public double getOpeness(){
        return eyeShape.getScaleY();
    }

    public void blink(){
        if(blink.getStatus() != Animation.Status.RUNNING){
            blink.playFromStart();
        }
    }

    public void setMorpherPath(double[] coordinates){
        eyeShape.setContent(ShapeMorpher.toSVGPath(coordinates));
    }

    public Emotion getCurrentStyle(){
        return currentStyle;
    }

    public void setStyle(Emotion emotion,boolean mirrored){
        blink.stop();

        currentStyle = emotion;



        eyeShape.setContent(ShapeMorpher.toSVGPath(EyePath.getPath(emotion)));

        eyeShape.setScaleX(mirrored ? -1.0 : 1.0);
        eyeShape.setScaleY(1.0);
    }

    @Override
    public void reset() {
        blink.stop();
        setOpeness(1.0);
        setStyle(DEFAULT, true);
        setRotation(0);
        setScale(1.0, 1.0);
        setOpacity(1.0);
        setVisible(true);

    }

    public void stopBlink() {
        blink.stop();
    }
}
