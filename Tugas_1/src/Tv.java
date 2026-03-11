public class Tv {
    int channel;
    int volumeLevel;
    boolean on;

    Tv(){

    }

    boolean turnOn(){
        on = true;
        return on;
    }

    boolean turnOff(){
        on = false;
        return on;
    }

    int setChannel(int newChannel){
        channel = newChannel;
        return channel;
    }

    int setVolume(int newVolume){
        volumeLevel = newVolume;
        return volumeLevel;
    }

    int channelUp(){
        channel++;
        return channel;
    }

    int channelDown(){
        channel--;
        return channel;
    }

    int volumeUp(){
        volumeLevel++;
        return volumeLevel;
    }

    int volumeDown(){
        volumeLevel--;
        return volumeLevel;
    }
}
