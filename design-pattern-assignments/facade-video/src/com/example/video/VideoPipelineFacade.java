package com.example.video;

import java.nio.file.Path;

public class VideoPipelineFacade {
    Decoder dc;
    Encoder enc;
    FilterEngine fe;
    LegacySharpen ls;
    
    public VideoPipelineFacade(Decoder dc, Encoder enc, FilterEngine fe, LegacySharpen ls) {
        this.dc = dc;
        this.enc = enc;
        this.fe = fe;
        this.ls = ls;
    }

    public Path process(Path src, Path out, boolean gray, Double scale, Integer sharpenStrength) {
        Frame[] frames = dc.decode(src);
        frames = fe.grayscale(frames);
        frames = fe.scale(frames, scale);
        frames = fe.sharpen(frames, sharpenStrength);
        frames = ls.applySharpen(frames, sharpenStrength);
        return enc.encode(frames, out);
    }
}
