package graphics;
import Models.Emotion;
import javafx.animation.Animation;
import javafx.animation.Interpolator;
import javafx.animation.KeyFrame;
import javafx.animation.KeyValue;
import javafx.animation.Timeline;
import javafx.scene.effect.DropShadow;
import javafx.scene.shape.Rectangle;
import javafx.scene.shape.SVGPath;
import javafx.util.Duration;

public class Cheek extends FaceComponent{
    private final SVGPath cheekShape;

    public Cheek(){
        super();

        cheekShape = new SVGPath();
        cheekShape.setContent(  "M -45 0 " +
                "A 45 22.5 0 0 1 45 0 " +
                "A 45 22.5 0 0 1 -45 0 Z");
        cheekShape.setFill(getColor());
        DropShadow glow = new DropShadow(12, getColor().deriveColor(0, 1, 1, 0.65));
        cheekShape.setEffect(glow);
        getNode().getChildren().add(cheekShape);

        reset();
    }

    public void setStyle(Emotion emotion){

        setVisible(emotion == Emotion.HAPPY);
        setOpacity(emotion == Emotion.HAPPY ? 0.45 : 0.0);
    }

    @Override
    public void reset() {
        setRotation(0);
        setScale(1.0, 1.0);
        setOpacity(0.0);
        setVisible(false);
    }
}
