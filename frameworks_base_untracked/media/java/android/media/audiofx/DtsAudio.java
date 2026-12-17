/*
 * Compatibility shim: ZTE/Nubia DTS:X Ultra (com.dts.dtsxultra) reflects on
 * android.media.audiofx.DtsAudio, a thin public wrapper over AudioEffect that exists in the
 * stock framework. Same API surface as stock.
 */
package android.media.audiofx;

import java.util.UUID;

/** @hide */
public class DtsAudio extends AudioEffect {
    public DtsAudio(UUID type, UUID uuid, int priority, int audioSession)
            throws IllegalStateException, IllegalArgumentException,
            UnsupportedOperationException, RuntimeException {
        super(type, uuid, priority, audioSession);
    }

    @Override
    public boolean getEnabled() throws IllegalStateException {
        return super.getEnabled();
    }

    @Override
    public int getParameter(byte[] param, byte[] value) throws IllegalStateException {
        return super.getParameter(param, value);
    }

    @Override
    public int setEnabled(boolean enabled) throws IllegalStateException {
        return super.setEnabled(enabled);
    }

    @Override
    public int setParameter(byte[] param, byte[] value) throws IllegalStateException {
        return super.setParameter(param, value);
    }
}
