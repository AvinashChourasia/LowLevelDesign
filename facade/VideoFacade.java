package facade;

public class VideoFacade {

    private final FileLoader loader = new FileLoader();
    private final CodecDetector detector = new CodecDetector();
    private final Converter converter = new Converter();
    private final Saver saver = new Saver();

    public void convertToMP4(String file){
        loader.load(file);
        String codec = detector.detectFile(file);
        converter.convert(file, codec);
        saver.save(file, "mp4");
    }
    
}
