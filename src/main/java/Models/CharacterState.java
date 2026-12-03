package Models;

public class CharacterState {
    private Emotion currentEmotion = Emotion.DEFAULT;
    private Emotion previousEmotion = Emotion.DEFAULT;
    private Gesture currentGesture = Gesture.NONE;
    private double intensity = 0.0;
    private boolean isListen = false;

    public CharacterState(Emotion emotion, Gesture gesture){
        currentEmotion = emotion;
        currentGesture = gesture;
    }
    public Emotion getCurrentEmotion(){
        return currentEmotion;
    }
    public Emotion getPreviousEmotion(){
        return previousEmotion;
    }
    public Gesture getCurrentGesture(){
        return currentGesture;
    }
    public double getIntensity(){
        return intensity;
    }
    public void changeEmotion(Emotion emotion){
        previousEmotion = currentEmotion;
        currentEmotion = emotion;
    }
    public void changeGesture(Gesture gesture){
        currentGesture = gesture;
    }
    public void setIntensity(double i){
        intensity = i;
    }
    public void resetState(){
          currentEmotion = Emotion.DEFAULT;
          previousEmotion = Emotion.DEFAULT;
          currentGesture = Gesture.NONE;
          intensity = 0.0;
          isListen = false;
    }
    public void startListening(){
        isListen = true;
    }
    public void stopListening(){
        isListen = false;
    }
}
