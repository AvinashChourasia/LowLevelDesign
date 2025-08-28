package adapter;

public class MediaAdapter implements MediaPlayer{
    
    private VLCPlayer v;

    public MediaAdapter(VLCPlayer v){
        this.v = v;
    }

    @Override
    public void play(String file){
        v.playVLC(file);
    }

}
