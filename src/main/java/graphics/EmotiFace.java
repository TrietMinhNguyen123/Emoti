package graphics;

import Models.Emotion;
import javafx.animation.Animation;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.scene.Group;
import javafx.util.Duration;

public class EmotiFace{
    private final Group root;
    private final Eye left_eye;
    private final Eyebrow left_eyebrow;
    private final Hand left_hand;
    private final Eye right_eye;
    private final Eyebrow  right_eyebrow;
    private final Hand  right_hand;
    private final Mouth mouth;
    private final Cheek left_cheek;
    private final Cheek right_cheek;
    private final EmotionMarks emotion_marks;
    public EmotiFace(){
        root = new Group();
        emotion_marks = new EmotionMarks();
        emotion_marks.setPosition(650,125);

        left_eye = new Eye();
        left_eye.setPosition(230, 236);
        right_eye = new Eye();
        right_eye.setPosition(570, 236);


        left_eyebrow = new Eyebrow();
        left_eyebrow.setPosition(230, 195);
        left_eyebrow.setVisible(true);
        left_eyebrow.setOpacity(1.0);
        left_eyebrow.setRotation(28);

        right_eyebrow = new Eyebrow();
        right_eyebrow.setPosition(570, 195);
        right_eyebrow.setVisible(true);
        right_eyebrow.setOpacity(1.0);
        right_eyebrow.setRotation(-28);

        left_cheek = new Cheek();
        right_cheek = new Cheek();
        left_cheek.setPosition(180, 310);
        right_cheek.setPosition(620, 310);
        left_cheek.setOpacity(0.7);
        right_cheek.setOpacity(0.7);
        left_cheek.setScale(1, 1);
        right_cheek.setScale(1, 1);

        mouth = new Mouth();
        mouth.setPosition(400, 365);

        left_hand = new Hand(false);
        right_hand = new Hand(true);
        left_hand.setPosition(90, 600);
        right_hand.setPosition(710, 600);
        left_hand.setRotation(0);
        right_hand.setRotation(0);
        left_hand.setScale(1.2, 1.2);
        right_hand.setScale(1.2, 1.2);
        left_hand.setVisible(true);
        left_hand.setOpacity(1 );
        right_hand.setVisible(true);
        right_hand.setOpacity(1);


//        root.setOnMouseClicked(event -> {eyes_blink();});

        root.getChildren().addAll(left_eyebrow.getNode(),left_eye.getNode(), right_eyebrow.getNode(), right_eye.getNode(),mouth.getNode(),left_hand.getNode(),right_hand.getNode(),left_cheek.getNode(),right_cheek.getNode(),emotion_marks.getNode());
        reset();

        Emotion emotion = Emotion.DEFAULT;
        left_cheek.setStyle(emotion);
        right_cheek.setStyle(emotion);
        right_eye.setStyle(emotion, true);
        left_eye.setStyle(emotion, false);
        mouth.setStyle(emotion);
        emotion_marks.setStyle(emotion);
        System.out.print("The y coordinates is: "+root.getLayoutY());

    }
    public Group getNode(){
        return root;
    }
    public void reset(){
        left_eye.reset();
        left_eye.setPosition(230, 236);
        left_eyebrow.reset();
        left_eyebrow.setPosition(230, 195);
        left_hand.reset();
        left_hand.setPosition(90, 600);
        right_eye.reset();
        right_eye.setPosition(570, 236);
        right_eyebrow.reset();
        right_eyebrow.setPosition(570, 195);
        right_hand.reset();
        right_hand.setPosition(710, 600);
        mouth.reset();
        mouth.setPosition(400, 365);
        left_cheek.reset();
        right_cheek.reset();

    }
    public void eyes_blink() {
    left_eye.blink();
    right_eye.blink();
    }
    public Eye getLeft_eye(){
        return left_eye;
    }
    public Eye getRight_eye(){
        return right_eye;
    }
    public Eyebrow getLeft_eyebrow(){
        return left_eyebrow;
    }
    public Eyebrow getRight_eyebrow(){
        return right_eyebrow;
    }
    public Hand getLeft_hand(){
        return left_hand;
    }
    public Hand getRight_hand(){
        return right_hand;
    }
    public Mouth getMouth(){
        return mouth;
    }
    public Cheek getLeft_chee(){return left_cheek;}
    public Cheek getRight_cheek(){return right_cheek;}
    public EmotionMarks getEmotion_marks() {return emotion_marks;}
    public double getMarksX(){
        return emotion_marks.getPositionX();
    }
    public double getMarksY(){
        return emotion_marks.getPositionY();
    }
}
