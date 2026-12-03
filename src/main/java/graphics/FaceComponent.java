package graphics;

import javafx.scene.Group;

import javafx.scene.paint.Color;
public abstract class FaceComponent {
    private final Group root = new Group();
    private final Color color =  Color.rgb(48, 231, 223);


    public Group getNode(){
        return root;
    }
    public Color getColor(){
        return color;
    }
    public void setPosition(double x, double y){
        root.setTranslateX(x);
        root.setTranslateY(y);
    }
    public void setRotation(double angle){
        root.setRotate(angle);
    }
    public void setScale(double x, double y){
        root.setScaleX(x);
        root.setScaleY(y);
    }
    public void setOpacity(double value){
        root.setOpacity(value);
    }
    public void setVisible(boolean state){
        root.setVisible(state);
    }

    public double getRotation(){
        return root.getRotate();
    }
    public double getOpacity(){
        return root.getOpacity();
    }
    public boolean getVisible(){
        return root.isVisible();
    }
    public double getScaleX(){
        return root.getScaleX();
    }
    public double getScaleY(){
        return root.getScaleY();
    }
    public double getPositionX(){
        return root.getLayoutX();
    }
    public double getPositionY(){
      return root.getLayoutY();
    };
    public abstract void reset();
}
