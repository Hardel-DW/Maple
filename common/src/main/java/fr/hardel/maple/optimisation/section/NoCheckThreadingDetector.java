package fr.hardel.maple.optimisation.section;

import net.minecraft.util.ThreadingDetector;

public final class NoCheckThreadingDetector extends ThreadingDetector {
    public NoCheckThreadingDetector() {
        super("PalettedContainer");
    }

    @Override
    public void checkAndLock() {
    }

    @Override
    public void checkAndUnlock() {
    }
}
