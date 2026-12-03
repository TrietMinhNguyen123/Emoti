package com.example.final_projectemoti_ai_emotional_face;

import Models.Emotion;
import animation.AnimationEngine;
import animation.ExpressionPose;
import animation.IdleAnimator;
import graphics.*;
import javafx.animation.*;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import javafx.util.Duration;

import animation.ShapeMorpher;
import javafx.scene.shape.SVGPath;
import javafx.scene.paint.Color;

import graphics.EyePath;
import Models.Emotion;

import javafx.beans.property.DoubleProperty;
import javafx.beans.property.SimpleDoubleProperty;

import java.io.IOException;

import static animation.ShapeMorpher.toSVGPath;

public class HelloApplication extends Application {
    @Override
    public void start
            (Stage stage) throws IOException {
        Pane pane = new Pane();
        Scene scene = new Scene(pane, 800, 600);
        stage.setScene(scene);
        EmotiFace emoti = new EmotiFace();

        AnimationEngine animationEngine = new AnimationEngine(emoti);
        IdleAnimator idleAnimator = new IdleAnimator(emoti, animationEngine);

        idleAnimator.start();
        scene.setOnKeyPressed(event -> {
            switch (event.getCode()) {
                case DIGIT1 -> animationEngine.transitionTo(Emotion.DEFAULT);
                case DIGIT2 -> animationEngine.transitionTo(Emotion.HAPPY);
                case DIGIT3 -> animationEngine.transitionTo(Emotion.SAD);
                case DIGIT4 -> animationEngine.transitionTo(Emotion.ANGRY);
                case DIGIT5 -> animationEngine.transitionTo(Emotion.SCARED);
                case DIGIT6 -> animationEngine.transitionTo(Emotion.INDIFFERENT);
                case DIGIT7 -> idleAnimator.start();
                case DIGIT8 -> idleAnimator.stop();
                default -> {}
            }
        });
        pane.setStyle("-fx-background-color: #0F0F0F");

        pane.getChildren().add(emoti.getNode());

        stage.show();
    }
}
