package io.bidmachine.media3.exoplayer.audio;

import androidx.annotation.Nullable;
import defpackage.dv9;
import defpackage.jl5;
import io.bidmachine.media3.common.b;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class AudioSink$InitializationException extends Exception {
    public final int audioTrackState;
    public final b format;
    public final boolean isRecoverable;

    /* JADX WARN: Illegal instructions before constructor call */
    public AudioSink$InitializationException(int i2, int i3, int i4, int i5, b bVar, boolean z, @Nullable Exception exc) {
        StringBuilder sbM = jl5.m(i2, i3, "AudioTrack init failed ", " Config(", ", ");
        dv9.r(i4, i5, ", ", ") ", sbM);
        sbM.append(bVar);
        sbM.append(z ? " (recoverable)" : "");
        this(sbM.toString(), i2, bVar, z, exc);
    }

    public AudioSink$InitializationException(String str, int i2, b bVar, boolean z, @Nullable Throwable th) {
        super(str, th);
        this.audioTrackState = i2;
        this.isRecoverable = z;
        this.format = bVar;
    }
}
