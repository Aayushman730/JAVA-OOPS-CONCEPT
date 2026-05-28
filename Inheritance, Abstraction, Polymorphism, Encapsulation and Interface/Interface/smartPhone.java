package Interface;

class phone{
    public void call() {
        System.out.println("Calling");
    }
    public void sms() {
        System.out.println("Messaging from Aayushman to Aayushman");
    }
}

interface camera {
    void click();
    void selfie();
    void frontCamera();
    void slowMotion();
}

interface musicPlayer {
    void play();
    void pause();
    void fastForward();
}

interface socialMedia {
    void whatsapp();
    void telegram();
    void instagram();
}

interface whatsapp {
    void videoCall();
    void chat();
    void voiceCall();
}

class smartphone extends phone implements camera , musicPlayer, socialMedia, whatsapp{
    //camera feature
    public void click() {
        System.out.println("Clicked photo");
    }
    public void selfie() {
        System.out.println("Clicked a selfie");
    }
    public void frontCamera() {
        System.out.println("Clicked photo :o");
    }
    public void slowMotion() {
        System.out.println("Recording a slow Motion video");
    }
    //music player feature
    public void play() {
        System.out.println("playing a song");
    }
    public void pause() {
        System.out.println("paused a song");
    }
    public void fastForward() {
        System.out.println("fast fowarded a song");
    }
    //social Media
    public void whatsapp() {
        System.out.println("Opening what's app");
    }
    public void instagram() {
        System.out.println("Opening instagram");
    }
    public void telegram() {
        System.out.println("Opening telegram");
    }
    //whats feature
    public void videoCall() {
        System.out.println("Video Calling to Unknown");
    }
    public void chat() {
        System.out.println("Chat is going to someone very special");
    }
    public void voiceCall() {
        System.out.println("Voice Calling to Unknown");
    }
}

public class smartPhone {

    public static void main(String args[]) {

        smartphone smph = new smartphone();
        System.out.println("SmartPhone feature:");
        smph.call();
        smph.sms();
        smph.selfie();
        smph.frontCamera();
        smph.click();
        smph.whatsapp();
        smph.chat();
        smph.videoCall();

        phone ph = smph;
        System.out.println("Nokia 3310 phone:");
        ph.call();
        ph.sms();

        camera cam = smph;
        System.out.println("Camera feature :");
        cam.click();
        cam.frontCamera();
        cam.selfie();

        musicPlayer mxplayer = smph;
        System.out.println("Music Player -> Carvaan");
        mxplayer.play();
        mxplayer.pause();
        mxplayer.fastForward();

    }
    
}
