package view.overlay;

import view.GamePanel;

import java.awt.*;
import view.Button;

public class SettingsOverlay extends Overlay{

    private Button backBtn;

    private Button soundButton;
    private Button noSoundButton;

    int screenWidth;
    int screenHeight;
    int scale;


    public SettingsOverlay(int screenWidth, int screenHeight, int scale) {
        this.screenWidth = screenWidth;
        this.screenHeight = screenHeight;
        this.scale = scale;

        loadAssets();
    }


    public void loadAssets() {
        backBtn = new Button("/menu/previous", 15*scale/3,15*scale/3, scale);
        soundButton= new Button("/menu/setting/sound_", (screenWidth/2)-72*scale/3, (screenHeight/2)-72*scale/3, scale);
        noSoundButton = new Button("/menu/setting/nosound_", (screenWidth/2)-72*scale/3, (screenHeight/2)-72*scale/3, scale);
    }


    public void draw(Graphics2D g2){
        if (GamePanel.sound){
            soundButton.draw(g2);
        }
        else {
            noSoundButton.draw(g2);
        }
        backBtn.draw(g2);
    }


    public Button getSoundButton() {
        return soundButton;
    }

    public Button getNoSoundButton(){
        return noSoundButton;
    }

    public Button getBackButton() {
        return backBtn;
    }
}
