package com.example.video;
import java.nio.file.Path;

public class App {
    public static void main(String[] args) {
        Decoder dec = new Decoder();
        FilterEngine fe = new FilterEngine();
        Encoder enc = new Encoder();
        LegacySharpen ls = new LegacySharpen();
        VideoPipelineFacade facade = new VideoPipelineFacade(dec, enc, fe, ls);
        Path out = facade.process(Path.of("in.mp4"), Path.of("out.mp4"), true, 0.5, 10);
        System.out.println("Wrote " + out);
    }
}
