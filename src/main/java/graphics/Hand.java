package graphics;

import javafx.scene.effect.DropShadow;
import javafx.scene.shape.SVGPath;

public class Hand extends FaceComponent{
    private final SVGPath handShape;
    private final boolean mirrored;

    public Hand(boolean mirrored){
        super();

        this.mirrored = mirrored;

        handShape = new SVGPath();

        handShape.setContent(
                "M -36 -11 " +
                        "C -52 -32 -29 -51 -12 -39 " +
                        "C 5 -59 35 -49 31 -27 " +
                        "L 22 4 " +
                        "L 30 16 " +
                        "C 45 39 13 60 -5 38 " +
                        "Z"
        );

        handShape.setFill(getColor());
        DropShadow glow = new DropShadow(12, getColor().deriveColor(0, 1, 1, 0.65));
        handShape.setEffect(glow);
        getNode().getChildren().add(handShape);
        reset();
    }
    @Override
    public void reset() {
        handShape.setScaleX(mirrored ? -1.0 : 1.0);
        setRotation(0);
        setScale(1.0, 1.0);
        setOpacity(0.0);
        setVisible(false);
    }
}
