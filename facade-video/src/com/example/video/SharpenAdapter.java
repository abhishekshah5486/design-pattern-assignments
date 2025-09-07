package com.example.video;

import java.util.Objects;

public class SharpenAdapter {
    private final LegacySharpen legacySharpen;

    public SharpenAdapter(LegacySharpen legacySharpen) {
        this.legacySharpen = Objects.requireNonNull(legacySharpen, "legacySharpen");
    }

    public Frame[] applySharpen(Frame[] frames, int strength) {
        Objects.requireNonNull(frames, "frames");
        
        // Convert frames to a handle string (simulating frame handles)
        String framesHandle = "FRAMES:" + frames.length;
        
        // Apply legacy sharpen
        legacySharpen.applySharpen(framesHandle, strength);
        
        // Return the same frames (in a real implementation, this would process the frames)
        // For this simulation, we'll return the frames as-is
        return frames;
    }
}
