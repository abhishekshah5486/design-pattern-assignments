package com.example.video;

import java.nio.file.Path;
import java.util.Objects;

public class VideoPipelineFacade {
    private final Decoder decoder;
    private final FilterEngine filterEngine;
    private final Encoder encoder;
    private final SharpenAdapter sharpenAdapter;

    public VideoPipelineFacade() {
        this.decoder = new Decoder();
        this.filterEngine = new FilterEngine();
        this.encoder = new Encoder();
        this.sharpenAdapter = new SharpenAdapter(new LegacySharpen());
    }

    public Path process(Path src, Path out, boolean gray, Double scale, Integer sharpenStrength) {
        Objects.requireNonNull(src, "src");
        Objects.requireNonNull(out, "out");

        // Decode the video
        Frame[] frames = decoder.decode(src);

        // Apply grayscale filter if requested
        if (gray) {
            frames = filterEngine.grayscale(frames);
        }

        // Apply scale if requested
        if (scale != null) {
            frames = filterEngine.scale(frames, scale);
        }

        // Apply sharpen if requested
        if (sharpenStrength != null && sharpenStrength > 0) {
            frames = sharpenAdapter.applySharpen(frames, sharpenStrength);
        }

        // Encode the final result
        return encoder.encode(frames, out);
    }
}
