package com.google.android.exoplayer2.audio;

import defpackage.dv9;
import defpackage.ox3;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class AudioSink$WriteException extends Exception {
    public final int errorCode;
    public final ox3 format;
    public final boolean isRecoverable;

    public AudioSink$WriteException(int i2, ox3 ox3Var, boolean z) {
        super(dv9.h("AudioTrack write failed: ", i2));
        this.isRecoverable = z;
        this.errorCode = i2;
        this.format = ox3Var;
    }
}
