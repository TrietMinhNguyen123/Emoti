package graphics;

import Models.Emotion;
import animation.ShapeMorpher;
import javafx.scene.effect.DropShadow;
import javafx.scene.paint.Color;
import javafx.scene.shape.QuadCurve;
import javafx.scene.shape.SVGPath;
import javafx.scene.shape.StrokeLineCap;

public class Mouth extends FaceComponent{
    private final SVGPath mouthShape;
    private Emotion currentEmotion = Emotion.DEFAULT;
    public Mouth(){
        super();

        mouthShape = new SVGPath();

        mouthShape.setFill(Color.TRANSPARENT);
        mouthShape.setStroke(getColor());
        mouthShape.setStrokeWidth(7);
        mouthShape.setStrokeLineCap(StrokeLineCap.ROUND);

        DropShadow glow = new DropShadow(12, getColor().deriveColor(0, 1, 1, 0.65));
        mouthShape.setEffect(glow);

        getNode().getChildren().add(mouthShape);
    }

    public Emotion getCurrentEmotion() {
        return currentEmotion;
    }

    public void setStyle(Emotion emotion){
        currentEmotion = emotion;
        mouthShape.setContent(ShapeMorpher.toSVGPath(MouthPath.getPath(emotion)));
        mouthShape.setFill(getColor());
    }

    public void setMorpherPath(double[] coordinates){
        mouthShape.setContent(ShapeMorpher.toSVGPath(coordinates));
    }    @Override
    public void reset() {
        setStyle(Emotion.DEFAULT);
        setRotation(0);
        setScale(1.0, 1.0);
        setOpacity(1.0);
        setVisible(true);
    }


}
