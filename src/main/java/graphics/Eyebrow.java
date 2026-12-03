package graphics;
import javafx.animation.Animation;
import javafx.animation.Interpolator;
import javafx.animation.KeyFrame;
import javafx.animation.KeyValue;
import javafx.animation.Timeline;
import javafx.scene.effect.DropShadow;
import javafx.scene.shape.Rectangle;
import javafx.util.Duration;

public class Eyebrow extends FaceComponent{
    private final Rectangle eyebrowShape;
    private final double width = 88;
    private  final double height = 14;

    public Eyebrow(){
        super();

        eyebrowShape = new Rectangle(-width/2, -height/2, width, height);

        eyebrowShape.setArcWidth(6);
        eyebrowShape.setArcHeight(6);
        eyebrowShape.setFill(getColor());
        DropShadow glow = new DropShadow(12, getColor().deriveColor(0, 1, 1, 0.65));
        eyebrowShape.setEffect(glow);

        getNode().getChildren().add(eyebrowShape);

        reset();
    }

    @Override
    public void reset() {
        setRotation(0);
        setScale(1.0, 1.0);
        setOpacity(0.0);
        setVisible(false);
    }

}
