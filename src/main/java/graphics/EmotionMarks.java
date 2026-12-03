package graphics;

import Models.Emotion;
import javafx.scene.Group;
import javafx.scene.effect.DropShadow;
import javafx.scene.shape.Line;
import javafx.scene.shape.SVGPath;
import javafx.scene.shape.StrokeLineCap;
import javafx.scene.shape.StrokeLineJoin;

public class EmotionMarks extends FaceComponent{
    private final Group angryMarks;
    private final Group scaredMarks;
    private final Line[] scaredLines;
    public EmotionMarks(){
        super();

        angryMarks = new Group();
        scaredMarks = new Group();

        String angryGeometry = "M -20 -5 H -5 V -20 " + "M 5 -20 V -5 H 20 " + "M 20 5 H 5 V 20 " + "M -5 20 V 5 H -20";

        SVGPath angryMarks_1 = createMarks(angryGeometry, 6);
        SVGPath angryMarks_2 = createMarks(angryGeometry, 6);
        SVGPath angryMarks_3 = createMarks(angryGeometry, 6);

        angryMarks_1.setTranslateX(-43);
        angryMarks_1.setScaleY(.8);
        angryMarks_1.setScaleX(.8);

        angryMarks_2.setTranslateX(5);
        angryMarks_2.setTranslateY(-35);
        angryMarks_2.setScaleY(.8);
        angryMarks_2.setScaleX(.8);

        angryMarks_3.setTranslateX(30);
        angryMarks_3.setTranslateY(24);
        angryMarks_3.setScaleX(1.25);
        angryMarks_3.setScaleY(1.25);

        scaredLines = new Line[] {
                createScaredLine(-23, -57, 36),
                createScaredLine(0, -57, 23),
                createScaredLine(23, -57, 58)
        };

        scaredMarks.getChildren().setAll(scaredLines);
        angryMarks.getChildren().addAll(angryMarks_1,angryMarks_2,angryMarks_3);

        SVGPath stressLines = createMarks( "M -23 -57 V 36 " + "M 0 -57 V 58 " + "M 23 -57 V 36", 12);

        stressLines.setOpacity(0.5);

        scaredMarks.getChildren().add(stressLines);

        getNode().getChildren().addAll(angryMarks, scaredMarks);

    }
    private Line createScaredLine(double x, double startY, double endY) {
        Line line = new Line(x, startY, x, endY);

        line.setStroke(getColor());
        line.setStrokeWidth(12);

        line.setStrokeLineCap(
                javafx.scene.shape.StrokeLineCap.ROUND
        );

        line.setOpacity(0.5);

        return line;
    }
    private SVGPath createMarks(String geometry, int strokeWidth){
        SVGPath marks = new SVGPath();

        marks.setContent(geometry);
        marks.setFill(null);
        marks.setStroke(getColor());
        marks.setStrokeWidth(strokeWidth);
        marks.setStrokeLineCap(StrokeLineCap.ROUND);
        marks.setStrokeLineJoin(StrokeLineJoin.ROUND);

        DropShadow glow = new DropShadow(12, getColor().deriveColor(0, 1, 1, 0.65));

        marks.setEffect(glow);


        return marks;
    }

    public void setStyle(Emotion emotion){
        scaredMarks.setVisible(emotion == Emotion.SCARED);
        angryMarks.setVisible(emotion == Emotion.ANGRY);
    }

    public void setAngryMarksOpacity(double opacity){
        angryMarks.setVisible(opacity > 0);
        angryMarks.setOpacity(opacity);
    }

    public double getSCaredMarksOpacity(){
        return scaredMarks.getOpacity();
    }

    public double getAngryMarksOpacity(){
        return angryMarks.getOpacity();
    }
    public void setScaredMarksOpacity(double opacity){
        scaredMarks.setVisible(opacity > 0);
        scaredMarks.setOpacity(opacity);
    }

    public Group getAngryMarks() {
        return angryMarks;
    }

    public Line[] getScaredLines() {
        return scaredLines.clone();
    }


    @Override
    public void reset() {
        setStyle(Emotion.DEFAULT);
        setRotation(0);
        setScale(1,1);
    }
}
