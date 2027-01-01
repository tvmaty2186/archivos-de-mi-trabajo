package com.google.android.exoplayer2.audio;

import defpackage.ox3;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class AudioSink$ConfigurationException extends Exception {
    public final ox3 format;

    public AudioSink$ConfigurationException(Throwable th, ox3 ox3Var) {
        super(th);
        this.format = ox3Var;
    }

    public AudioSink$ConfigurationException(String str, ox3 ox3Var) {
        super(str);
        this.format = ox3Var;
    }
}
