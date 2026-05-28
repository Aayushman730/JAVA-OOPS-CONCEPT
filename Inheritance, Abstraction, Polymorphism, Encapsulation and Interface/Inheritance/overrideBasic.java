package Inheritance;

class classicTV {
    public void changeChannel() {
        System.out.println("Tv channel has changed");
    }
    public void switchON() {
        System.out.println("TV is switched ON");
    }
}

class smartTV extends classicTV{
    @Override
    public void switchON() {
        System.out.println("Smart TV has switched ON");
    }
    @Override
    public void changeChannel() {
        System.out.println("Smart TV channel has changed");
    }
    public void wifiAccess() {
        System.out.println("Wifi access is provided to TV");
    }

}

public class overrideBasic {

    public static void main(String args[]) {
        classicTV t = new classicTV();
        t.switchON();
        smartTV sm = new smartTV();
        sm.switchON();
    }
    
}
